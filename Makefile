#!/bin/bash

controller:
	javac Protocol.java Logger.java CLogger.java Index.java Controller.java
	java Controller 12355 2 5000 15000


dstore:
	javac Protocol.java Logger.java DLogger.java Dstore.java
	java Dstore $(P) 12355 5000 $(FOLDER)
