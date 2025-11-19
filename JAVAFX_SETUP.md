# 📦 JAVAFX INSTALLATION GUIDE

## Quick Setup for JavaFX 21 LTS

### ✅ What You Need

JavaFX SDK 21 LTS (matches your Java 21)

### 📥 Installation Steps

#### **Windows**

1. **Download JavaFX SDK 21 (Windows)**
   - Visit: https://gluonhq.com/products/javafx/
   - Select: **JavaFX SDK 21 LTS** → **Windows x64**
   - Download the ZIP file

2. **Extract to Standard Location**
   ```
   Extract to: C:\javafx-sdk-21
   ```
   
   Final path should be:
   ```
   C:\javafx-sdk-21\lib\javafx.base.jar
   C:\javafx-sdk-21\lib\javafx.controls.jar
   (and other JAR files)
   ```

3. **Done!**
   - Run `run.bat` - it will auto-detect JavaFX

#### **Linux**

1. **Download JavaFX SDK 21 (Linux x64)**
   - Visit: https://gluonhq.com/products/javafx/
   - Select: **JavaFX SDK 21 LTS** → **Linux x64**

2. **Extract to Standard Location**
   ```bash
   mkdir -p /opt/javafx-sdk-21
   sudo unzip javafx-sdk-21-linux-x64.zip -d /opt/
   ```

3. **Or extract to home directory**
   ```bash
   unzip javafx-sdk-21-linux-x64.zip -d ~/
   ```

4. **Done!**
   - Run `bash run.sh` - it will auto-detect JavaFX

#### **macOS**

1. **Download JavaFX SDK 21 (macOS ARM64 or x64)**
   - Visit: https://gluonhq.com/products/javafx/
   - Select: **JavaFX SDK 21 LTS** → **macOS ARM64** (M1/M2) or **macOS x64** (Intel)

2. **Extract to Home Directory**
   ```bash
   unzip javafx-sdk-21-mac-aarch64.zip -d ~/
   # or for Intel:
   unzip javafx-sdk-21-mac-x64.zip -d ~/
   ```

3. **Or extract to /usr/local**
   ```bash
   sudo unzip javafx-sdk-21-mac-aarch64.zip -d /usr/local/
   ```

4. **Done!**
   - Run `bash run.sh` - it will auto-detect JavaFX

---

## 🔍 Verify Installation

### Windows
```bash
cd C:\javafx-sdk-21\lib
dir *.jar          # Should show many JAR files
```

### Linux/Mac
```bash
ls ~/javafx-sdk-21/lib/
# or
ls /opt/javafx-sdk-21/lib/
# Should show many JAR files
```

---

## 🚀 Auto-Detection Paths

The `run.bat` and `run.sh` scripts automatically check these locations:

**Windows**:
- `C:\javafx-sdk-21`
- `C:\Program Files\javafx-sdk-21`

**Linux**:
- `/opt/javafx-sdk-21`
- `~/javafx-sdk-21`
- `/usr/local/javafx-sdk-21`

**macOS**:
- `~/javafx-sdk-21`
- `/usr/local/javafx-sdk-21`

---

## 📝 Manual Installation (Advanced)

If standard paths don't work, edit the run script:

### Windows (run.bat)
```batch
set JAVAFX_PATH=C:\your\custom\path\javafx-sdk-21
```

### Linux/Mac (run.sh)
```bash
JAVAFX_PATH="/your/custom/path/javafx-sdk-21"
```

---

## ❓ Troubleshooting

### Issue: "JavaFX SDK not found"
**Solution**: Verify extraction path is correct and contains `lib` folder

### Issue: "Module not found: javafx.controls"
**Solution**: 
- Verify JavaFX is in correct location
- Check that `javafx.controls.jar` exists in `lib/` folder

### Issue: "Cannot find module-info.class"
**Solution**: Use JavaFX SDK (not JFX), version must match Java version (21)

### Issue: Compilation works but runtime error
**Solution**: 
- Verify `--module-path` is correct
- Check `--add-modules` includes `javafx.controls,javafx.fxml`

---

## ✨ After Installation

Once JavaFX is installed:

1. **Windows**:
   ```bash
   cd C:\Users\Aditya\OneDrive\Desktop\Java_Final
   run.bat
   ```

2. **Linux/Mac**:
   ```bash
   cd ~/Desktop/Java_Final
   bash run.sh
   ```

---

## 📚 Resources

- **Official JavaFX**: https://gluonhq.com/products/javafx/
- **JavaFX Documentation**: https://openjfx.io/
- **JavaFX Samples**: https://github.com/openjfx/javafx-samples

---

## ✅ Success Indicators

After running the script:
- ✅ Application compiles without errors
- ✅ GUI window opens
- ✅ Dashboard displays with buttons
- ✅ Database connects (no connection errors)

---

**JavaFX is now ready to use!** 🎉
