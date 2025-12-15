SRC_DIR := main
OUT_DIR := out
LIB_DIR := main/lib
ARGS ?=

SOURCES := $(shell find $(SRC_DIR) -name "*.java")

build:
	mkdir -p $(OUT_DIR)
	javac -cp  "$(LIB_DIR)/*" -d $(OUT_DIR) $(SOURCES)

run:
	java -cp "$(OUT_DIR):$(LIB_DIR)/*" Tema1 $(ARGS)

clean:
	rm -rf $(OUT_DIR)