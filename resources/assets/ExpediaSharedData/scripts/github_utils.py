import os
import sys
from github3 import enterprise_login
import subprocess
import traceback

def are_changes_present():
    hasChangesCommand = subprocess.Popen(['git', 'status', '--porcelain'], stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    hasChanges, hasChangesErr = hasChangesCommand.communicate()
    return hasChanges != ""

def create_pr(branchName, commitMessage, baseBranchName, prBody):
    # Public github
    github = login(token=os.environ['GITHUB_ACCESS_TOKEN'])
    # Enterprise github
    #github = enterprise_login(
    #    url='https://github.expedia.biz',
    #    token=os.environ['GITHUB_ACCESS_TOKEN']
    #)
    repo = github.repository('eg-internal', 'ewe-nativeapps-shared-data')

    print("branchName = " + branchName)
    print("commitMessage = " + commitMessage)
    print("baseBranchName = " + baseBranchName)
    print("prBody = " + prBody)

    try:
        subprocess.check_call('git add .'.split())
        subprocess.check_call('git status'.split())
        subprocess.check_call('git checkout -b {branchName}'.format(branchName=branchName).split())
        commitCommandWords = 'git -c user.name="ewe-mergebot" -c user.email="mobiataauto@gmail.com" commit -m'.split()
        commitCommandWords.append(commitMessage)
        subprocess.check_call(commitCommandWords)

    except:
        subprocess.check_call('git checkout -- .'.split())
        print("Unable to create commit locally. Stack Trace: \n{stack_trace}".format(stack_trace=traceback.format_exc()))
        sys.exit(1)

    print("Commit created. Pushing changes")

    os.system('git push origin {branchName}'.format(branchName=branchName))

    print("Creating pull request")
    pr = repo.create_pull(commitMessage, baseBranchName.replace("origin/", ""), branchName, prBody)

    # Write PR URL to build properties file
    pullRequestURL = pr.html_url
    propertiesFile = open("build.properties", "a")
    propertiesFile.write("PULL_REQUEST_URL={pullRequestURL}".format(pullRequestURL=pullRequestURL))
    propertiesFile.close()

    print("Deleting local branch.")
    try:
        subprocess.check_call('git checkout {baseBranchName}'.format(baseBranchName=baseBranchName).split())
        subprocess.check_call('git branch -D {branchName}'.format(branchName=branchName).split())
    except:
        # Not exiting with failure from here as the only thing it impacts is cleanup of the just created branch.
        # Since branch names guaranteed to be unique (they are created with Jenkins Build Number in them), we are not getting noisy about this error.
        print("Unable to delete local branch. Stack Trace: \n{stack_trace}".format(stack_trace=traceback.format_exc()))
