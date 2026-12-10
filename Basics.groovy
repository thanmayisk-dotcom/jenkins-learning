def project = "My Java Project"
def tools = ["Git", "Java", "Gradle"]

println "===== BUILD STARTED ====="
println "Project: ${project}"

for (tool in tools) {
    println "Tool detected: ${tool}"
}

def buildStatus = "SUCCESS"

if (buildStatus == "SUCCESS") {
    println "BUILD SUCCESSFUL!"
} else {
    println "BUILD FAILED!"
}

println "===== BUILD FINISHED ====="