import requests
import json
import sys
import os
from github_utils import create_pr
from github_utils import are_changes_present

brands = ["Expedia", "Orbitz", "CarRentals", "CheapTickets", "Ebookers", "LastMinute", "MrJet", "Travelocity", "Wotif", "HCom", "Vrbo", "HomeAwayBrands"]
resourcesPath = 'Sources/ExpediaSharedData/Resources'

def fetchSiteConfig(brand):
    url = 'https://bex-api-metadata.us-west-2.test.expedia.com/graphql'
    queryFile = '{resourcesPath}/queries/platform/siteConfigurations.graphql'.format(resourcesPath=resourcesPath)
    variablesFile = '{resourcesPath}/queries/variables/{brand}SiteConfigVariables.json'.format(resourcesPath=resourcesPath, brand=brand)
    siteConfigFile = '{resourcesPath}/siteConfigs/{brand}SiteConfigs.json'.format(resourcesPath=resourcesPath, brand=brand)

    with open(queryFile, 'r') as file:
        query = file.read()

    variables = json.load(open(variablesFile, "r"))
    headers = {
      "Client-Info": "bex-mobile-site-config-download-script"
    }

    response = requests.post(url=url, json={'query': query, 'variables': variables}, headers=headers, verify=False).json()

    errors = None
    try:
       errors = response["errors"]
    except KeyError:
        print("No API errors found for {brand}".format(brand = brand))
    if errors:
        print("Error while executing query...")
        print(errors)
        sys.exit(1)

    del response["extensions"]

    if not os.path.exists('{resourcesPath}/siteConfigs'.format(resourcesPath=resourcesPath)):
        os.makedirs('{resourcesPath}/siteConfigs'.format(resourcesPath=resourcesPath))

    with open(siteConfigFile, 'w') as f:
        json.dump(response, f, indent=4)

def validateConfigs(brand):
    oldConfigFile = '{resourcesPath}/{brand}PointOfSaleConfig.json'.format(resourcesPath=resourcesPath, brand=brand)
    oldConfigs = json.load(open(oldConfigFile, "r"))
    oldConfigSiteIds = []
    for pos in oldConfigs.keys():
        oldConfigSiteIds.append(oldConfigs[pos]["siteId"])
    oldConfigSiteIds.sort()
    print("Old config site ids for {brand} are {ids}".format(brand = brand, ids = oldConfigSiteIds))

    newConfigFile = '{resourcesPath}/siteConfigs/{brand}SiteConfigs.json'.format(resourcesPath=resourcesPath, brand=brand)
    newConfigs = json.load(open(newConfigFile, "r"))
    newConfigSiteIds = []

    for siteConfig in newConfigs["data"]["siteConfigurations"]:
        newConfigSiteIds.append(siteConfig["siteId"])
    newConfigSiteIds.sort()
    print("New config site ids for {brand} are {ids}".format(brand = brand, ids = newConfigSiteIds))
    if (newConfigSiteIds != oldConfigSiteIds):
        print("Mismatch in new and old configuration site IDs for {brand}".format(brand = brand))
        sys.exit(1)
    print("Validated site ids")

def main():
    for brand in brands:
        fetchSiteConfig(brand)
        validateConfigs(brand)
    buildNumber = os.getenv('BUILD_NUMBER')
    branchName = "siteConfig-update-{buildNumber}".format(buildNumber=buildNumber)
    commitMessage = "Updated site configurations"
    baseBranchName = "origin/master"
    if are_changes_present():
        print("Found changes. Creating PR.")
        create_pr(branchName, commitMessage, baseBranchName, "")
    else:
        print("No changes found. Skipping PR creation.")

if __name__ == "__main__":
    sys.exit(main())
