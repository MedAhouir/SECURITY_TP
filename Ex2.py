from flask import Flask, request, jsonify
import hashlib

app = Flask(__name__)


# Chiffrement Vigenère

def chiffrer_vigenere(text, key):
    result = ""
    key = key.lower()
    j = 0

    for c in text:
        if c.isalpha():
            base = ord('A') if c.isupper() else ord('a')
            shift = ord(key[j % len(key)]) - ord('a')
            encrypted = chr((ord(c) - base + shift) % 26 + base)
            result += encrypted
            j += 1
        else:
            result += c

    return result



# Déchiffrement Vigenère

def dechiffrer_vigenere(text, key):
    result = ""
    key = key.lower()
    j = 0

    for c in text:
        if c.isalpha():
            base = ord('A') if c.isupper() else ord('a')
            shift = ord(key[j % len(key)]) - ord('a')
            decrypted = chr((ord(c) - base - shift) % 26 + base)
            result += decrypted
            j += 1
        else:
            result += c

    return result



# SHA-256

def sha256_text(text):
    return hashlib.sha256(text.encode('utf-8')).hexdigest()



# Routes

@app.route('/')
def home():
    return "API is running..."

# POST /crypt

@app.route('/crypt', methods=['POST'])
def crypt():
    data = request.get_json()

    if not data or 'text' not in data or 'key' not in data:
        return jsonify({"error": "Veuillez fournir 'text' et 'key' en JSON"}), 400

    text = data['text']
    key = data['key']

    if not key.isalpha():
        return jsonify({"error": "La cle doit contenir seulement des lettres"}), 400

    result = chiffrer_vigenere(text, key)

    return jsonify({
        "operation": "chiffrement",
        "text_original": text,
        "key": key,
        "result": result
    })


# GET /decrypt?text=RIJVS&key=KEY
@app.route('/decrypt', methods=['GET'])
def decrypt():
    text = request.args.get('text')
    key = request.args.get('key')

    if not text or not key:
        return jsonify({"error": "Veuillez fournir 'text' et 'key' dans l'URL"}), 400

    if not key.isalpha():
        return jsonify({"error": "La cle doit contenir seulement des lettres"}), 400

    result = dechiffrer_vigenere(text, key)

    return jsonify({
        "operation": "dechiffrement",
        "text_chiffre": text,
        "key": key,
        "result": result
    })


# POST /hash

@app.route('/hash', methods=['POST'])
def hash_route():
    data = request.get_json()

    if not data or 'text' not in data:
        return jsonify({"error": "Veuillez fournir 'text' en JSON"}), 400

    text = data['text']
    result = sha256_text(text)

    return jsonify({
        "operation": "sha256",
        "text": text,
        "hash": result
    })


# POST /compare

@app.route('/compare', methods=['POST'])
def compare_hash():
    data = request.get_json()

    if not data or 'hash1' not in data or 'hash2' not in data:
        return jsonify({"error": "Veuillez fournir 'hash1' et 'hash2' en JSON"}), 400

    hash1 = data['hash1']
    hash2 = data['hash2']

    return jsonify({
        "operation": "comparaison",
        "identiques": hash1 == hash2,
        "message": "Aucune modification" if hash1 == hash2 else "Modification detectee"
    })


if __name__ == '__main__':
    app.run(debug=True)