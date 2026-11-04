# Day 1 notes

## JDK vs JVM
(What does each one do? Which one compiles my code and which one runs it?)
JDK is the java development kit. it contains all the tools to build compile package. The jdk has jre plus build and compile tools inside it. javac compiles the java code which is inside the jdk. the jre inside the jdk has the jvm plus standard libraries. so jre is for running java programs. its a runtime environment. the jvm it has is a java virtual machine which runs the compiled byte code into any os. mvn also comes with jdk under build tools i guess. so basically jdk has jre to run programs, javac to compile, mvn as build tools. jre has jvm is an engine which runs the byte code and it also has standard libraries to run programs. 

## Maven vs npm
(What does each do? What is the file that lists dependencies? Where are the downloaded libraries stored?)
maven is for installing and managing the dependencies and building the source code for java projects. npm does the same for js projects. the file that lists dependencies in java is the pom.xml file and in js it is the package.json file. the downloaded libraries are stored in .m2/repository in java projects and in node_modules in js projects. the downloaded libraries for java project is for the whole system and not for particular projects. but node modules libraries are for individual projects. mvn similar to npm handles the build lifecycle. mvn test and mvn package.

## What is a pull request?
(Why use one instead of pushing straight to main?)
A pull request is a merging process between two remote branches. main will be the production code so for seamless development will create branches and work simultaneously with multiple teams and collaborate with team members and push codes to respective branches and finally once code is stabilized will pull request it and merge it to main branch. this is one of the example of pull request.
pull request is for viewiing the changes and running ci builds and tests on the to be merged changes and comment on it, review it and to get it approved. 

## git merge vs git rebase: what’s the difference?
git merge does merge the commits from target to source branch keeping all history. git rebase does realigns with the latest commit of the target branch and rewrites the histories. should not do rebase if the branch is already shared to someone or using the histories to track commits. git merge is used to keep up the source branch synced to target branch with latest commits. merge creates a merge commit that ties both the branches commits together. rebase creates a linear history with new commit ids.

## git fetch vs git pull: what’s the difference?
git fetch fetched the target branch and keeps it in local bookmark of the target branch. does not show any conflicts since merge is not done. git pull fetches the code from target branch and meerges with local branch and shows conflict if any. 
