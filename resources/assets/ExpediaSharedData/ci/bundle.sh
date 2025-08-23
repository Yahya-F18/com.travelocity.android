#!/bin/bash

export GEM_HOME="vendor/gem"
export GEM_PATH="vendor/gem"
if [ ! -x "$GEM_HOME/bin/bundle" ] ; then
  gem install -N bundler:2.1.2
fi

./vendor/gem/bin/bundle "$@"
