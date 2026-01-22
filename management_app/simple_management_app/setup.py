import subprocess
import os

currDir = os.curdir
App_java_file = currDir +'/src/com/minhcreator/main/' + 'App.java'

lib_dir = os.path.join(currDir, 'lib')

dependencies = []
lib_file = os.listdir(lib_dir)
for path in lib_file:
    dependencies.append("./lib/" + path) 

cwd = currDir + '/src/com/minhcreator/main'
library_dir = ";".join(dependencies)
re = subprocess.run(['java', App_java_file], shell=True, capture_output=True, text=True, cwd=cwd, check=True)
print(re.stdout)
