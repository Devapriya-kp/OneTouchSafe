```
# OneTouchSafe 🔐

OneTouchSafe is a Java-based desktop application that enables users to securely encrypt and decrypt entire folders using a simple graphical interface. The application combines a Java Swing frontend with an AES-based encryption backend to ensure data confidentiality while remaining easy to use.

---

## 📌 Project Objective

The objective of OneTouchSafe is to provide a **simple and effective file security solution**.  
Users can protect sensitive files without requiring prior knowledge of cryptography or command-line tools.

The project demonstrates:
- Secure file handling
- Encryption using industry-standard algorithms
- Clear separation between frontend and backend
- Practical use of Object-Oriented Programming concepts

---

## 🧩 Features

- Encrypt all files inside a selected folder
- Decrypt previously encrypted `.enc` files
- Recursive folder scanning (includes subfolders)
- AES (Advanced Encryption Standard) encryption
- Java Swing-based graphical user interface
- Proper error handling using custom exceptions

---

## 🖥️ Technology Stack

- **Programming Language:** Java  
- **Frontend:** Java Swing  
- **Backend:** Core Java  
- **Encryption Algorithm:** AES (CBC mode with PKCS5 padding)  
- **Key Derivation:** PBKDF2 with HMAC-SHA256  

---

## 🏗️ Project Structure

```
OneTouchSafe/
│
├── src/
│   ├── app/      → Application entry point
│   ├── ui/       → Java Swing UI components
│   ├── file/     → Folder scanning and file handling logic
│   ├── crypto/   → AES encryption and decryption services
│   └── util/     → Utility classes and custom exceptions
│
├── out/          → Compiled output (ignored in Git)
├── README.md
```

---

## ⚙️ How the Application Works

### Encryption Process
1. User clicks **Encrypt Folder**
2. A folder is selected using a file chooser
3. The backend scans all files recursively
4. Each file is encrypted using AES
5. Encrypted files are saved with a `.enc` extension

### Decryption Process
1. User clicks **Decrypt Folder**
2. The application scans for `.enc` files
3. Files are decrypted using the same encryption key
4. Original files are restored

---

## ▶️ How to Run the Project

### Compile the source code
```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName)
```

### Run the application
```powershell
java -cp out app.Main
```

---

## 📚 Concepts Demonstrated

- Object-Oriented Programming (OOP)
- File Input/Output operations
- Cryptography using AES
- Java Swing GUI development
- Exception handling
- Modular and layered project design

---

## 👥 Team Members

- **Devapriya** – Backend development and system integration
- **Thashya** – Frontend development using Java Swing

---

## 📝 Notes

- The encryption password is fixed for demonstration purposes.
- The focus of the UI is functionality rather than visual styling.
- This project is intended for academic and learning purposes.

---

## ✅ Conclusion

OneTouchSafe is a functional desktop application that securely encrypts and decrypts files using AES encryption. The project highlights clean software design, separation of concerns, and practical implementation of security concepts in Java.
```
