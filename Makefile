build:
	.\app\gradlew -p app spotlessApply
	.\app\gradlew -p app clean build

install:
	.\app\gradlew -p app clean install

run-dist:
	.\app\build\install\app\bin\app.bat


run-dist-h:
	.\app\build\install\app\bin\app.bat -h

run-dist-V:
	.\app\build\install\app\bin\app.bat -V

run-gendiff:
	.\app\build\install\app\bin\app.bat -p filesExample\file1.json filesExample\file2.json

format:
	.\app\gradlew -p app spotlessApply

.PHONY: build install
