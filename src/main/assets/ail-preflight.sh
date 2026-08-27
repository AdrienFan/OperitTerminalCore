#!/usr/bin/env bash
set -euo pipefail
repo=/root/laner/projects/AI-Limbs-Public-Build
cd "$repo"
echo 'Checking whitespace/errors...'
git diff --check
echo 'Checking submodule pointer...'
git submodule status -- terminal
echo 'Checking worktree...'
git status --short --branch
echo 'Preflight OK'
