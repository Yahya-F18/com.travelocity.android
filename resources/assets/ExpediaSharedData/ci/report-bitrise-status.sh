#!/bin/zsh

set -e

# AccesToken created at https://github.expedia.biz/settings/tokens
# Runtime is based on environment variables set by other Bitrise steps during CI

usage () { echo "Usage: $0 [-x <status_context>] [-b <pending|result>]" 1>&2; exit 1; }

while getopts ":x:b:" o; do
  case "${o}" in
      x) x=${OPTARG}
      ;;
      b) b=${OPTARG}
      ;;
      *) usage
      ;;
     : ) echo "Option -$OPTARG requires an argument" >&2
     exit
     ;;
  esac
done
shift $((OPTIND -1))

if [ -z "${x}" ] || [ -z "${b}" ]; then
    usage
fi

status_context=${x}
echo "status context is : ${status_context}"
echo "build status is : ${b}"

# Sets value of COMMIT_HASH based on code push / pull request trigger_type
if [ -z "$BITRISE_GIT_COMMIT" ]; then
  echo "Code push build detected" # BITRISE_GIT_COMMIT env variable is empty. Assuming this is a code push build
  COMMIT_HASH=$GIT_CLONE_COMMIT_HASH
elif [ "$PRID" != "0" ]; then
  echo "Pull request build detected" #BITRISE_GIT_COMMIT env variable is not empty, and PRID is not zero. Assuming this is a pull request build, so SHA is inherited from the GitHub API payload
  COMMIT_HASH=$BITRISE_GIT_COMMIT
else
  echo "Invalid values! Terminating"
  exit
fi


if [ "${b}" = "pending" ]; then
  echo "BUILD IN PROGRESS"

  GITHUB_BUILD_STATE="pending"
  GITHUB_DESCRIPTION="Build in progress"


  echo curl -k -H "Authorization: token $GITHUB_STATUS_TOKEN" --request POST --data "{\"state\": \"$GITHUB_BUILD_STATE\", \"description\": \"$GITHUB_DESCRIPTION\", \"target_url\": \"$BITRISE_BUILD_URL\", \"context\": \"$status_context\"}" $GIT_API_URL/statuses/$COMMIT_HASH


  curl -k -H "Authorization: token $GITHUB_STATUS_TOKEN" --request POST --data "{\"state\": \"$GITHUB_BUILD_STATE\", \"description\": \"$GITHUB_DESCRIPTION\", \"target_url\": \"$BITRISE_BUILD_URL\", \"context\": \"$status_context\"}" $GIT_API_URL/statuses/$COMMIT_HASH

elif [ "${b}" = "result" ]; then
  echo "BUILD RESULT"
  echo "$BITRISE_BUILD_STATUS"

  if [ "$BITRISE_BUILD_STATUS" = "0" ]; then
    GITHUB_BUILD_STATE="success"
    GITHUB_DESCRIPTION="Build Passed : $BITRISE_BUILD_NUMBER"
  else
    GITHUB_BUILD_STATE="failure"
    GITHUB_DESCRIPTION="Build Failed : $BITRISE_BUILD_NUMBER"
  fi

  curl -k -H "Authorization: token $GITHUB_STATUS_TOKEN" --request POST --data "{\"state\": \"$GITHUB_BUILD_STATE\", \"description\": \"$GITHUB_DESCRIPTION\", \"target_url\": \"$BITRISE_BUILD_URL\", \"context\": \"$status_context\"}" $GIT_API_URL/statuses/$COMMIT_HASH

else
  echo "Invalid build status passed as argument '-b'! Terminating"
  exit
fi
