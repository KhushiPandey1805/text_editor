# Java Swing Text Editor

## Overview

A desktop text editor built using Java Swing that provides basic text editing functionality along with customizable fonts, colors, and file management features. The project was developed as a GUI-based application to explore event-driven programming, Java Swing components, and file handling. This was developed as part of a Computer Science Project in 12th Grade.

## Features

### File Operations

* Create a new document
* Open existing text files
* Save documents to disk
* Print documents
* Prompt to save unsaved work before closing or creating a new file

### Text Editing

* Cut, copy, and paste support
* Scrollable text area
* Adjustable font size

### Font Customization

* Multiple font options:

  * Times New Roman
  * Comic Sans MS
  * Segoe Script
  * Default system font
* Font styles:

  * Plain
  * Bold
  * Italic

### Appearance Customization

* Change text color
* Change background color
* Multiple predefined color options

### User Assistance

* About dialog
* Built-in usage instructions

## Technologies Used

* Java
* Java Swing
* AWT Event Handling
* File I/O (BufferedReader, BufferedWriter, FileReader, FileWriter)

## Project Structure

The application is implemented in a single Java class:

* `editor` – Main application window and event handler
* `JTextArea` – Text editing area
* `JMenuBar` – Application menu system
* `JFileChooser` – File open/save dialogs
* `JOptionPane` – User prompts and dialogs

## How to Run

### Compile

```bash
javac editor.java
```

### Execute

```bash
java editor
```

## Learning Outcomes

This project demonstrates:

* GUI development using Java Swing
* Event-driven programming with ActionListener
* File handling and persistence
* Menu-driven desktop application design
* User interaction through dialogs and prompts
* Dynamic customization of fonts and colors

## Future Improvements

Potential enhancements include:

* Undo/Redo functionality
* Keyboard shortcuts
* Find and Replace
* Multiple tabs
* Syntax highlighting
* Auto-save support
* Rich text formatting
* Dark mode themes

