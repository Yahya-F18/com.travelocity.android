#!/bin/bash

./ci/bundle.sh check --path=vendor/bundle || (rm -rf vendor && sh ./ci/bundle.sh install --path=vendor/bundle --jobs=4 --retry=3)
