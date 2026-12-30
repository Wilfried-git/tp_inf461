#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
package_dir="$project_dir/src/main/java/com/bank/multi_operator_backend"

if [[ ! -d "$package_dir" ]]; then
	printf 'Package directory not found: %s\n' "$package_dir" >&2
	exit 1
fi

modules=()
for module_dir in "$package_dir"/*/; do
	[[ -d "$module_dir" ]] || continue
	modules+=("$(basename "$module_dir")")
done

if [[ ${#modules[@]} -eq 0 ]]; then
	printf 'No modules found under %s\n' "$package_dir" >&2
	exit 1
fi

cd "$project_dir"
for module in "${modules[@]}"; do
	printf 'Generating diagram for module: %s\n' "$module"
	./mvnw compile -Puml "-Duml.module=$module"
done