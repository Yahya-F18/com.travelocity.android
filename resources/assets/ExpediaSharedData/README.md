ExpediaSharedData
=

This repo contains all the configuration information for different POS for the Expedia App as well as other MultiBrand Apps.

It contains files for all the brands in which configuration related changes such as enabling/disabling a particular LOB for a specific POS, adding a flag to enable a feature on a specific App/POS are present.

For each of the apps, it also contains information about the supported Locales, Languages and various URLs and Phone Numbers which are used in the respective apps.

## Releases

When making changes to any of the configuration files, please create a new release using [semantic versioning](https://semver.org) and update the ExpediaSharedData package dependency in `ewe-ios-eb` to point to your new release. This will enable your changes to be pulled in by the iOS app. 

You will need to create a new tag and release manually via: https://github.com/eg-internal/ewe-nativeapps-shared-data/releases/new 

Once done, that will kick off the job to publish the new version to Artifactory.

If you are adding new configuration files and want to expose these to the iOS app, please add a helper class in `ExpediaSharedDataProviders.swift` to enable your JSON to be accessed when this repo is consumed using Swift Package Manager (SPM).

To read more: [ExpediaSharedData Confluence Page](https://confluence.expedia.biz/pages/viewpage.action?spaceKey=EngagementMobileTrips&title=Shared+Data).
