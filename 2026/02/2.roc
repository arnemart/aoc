import "input.txt" as input : Str

priorities = Dict.from_list([
  (114, 0), (118, 1), (98, 2), (103, 3), (121, 4), (111, 5)
])

walk = |dist, waypoints, pattern| {
  match waypoints {
    [] => dist
    [waypoint, .. as rest] => {
      i = pattern.find_first_index(|v| v == waypoint) ?? 1
      walk(dist + i + 1, rest, pattern.drop_first(i + 1).concat(pattern.take_first(i + 1)))
    }
  }
}

main! = |_args| {
  prog = input.to_utf8()
  sorted_prog = prog.sort_by(|w| priorities.get(w) ?? 0)

  part1 = walk(0, prog, "oygbvr".to_utf8())
  part2 = walk(0, sorted_prog, "oygbvr".to_utf8())

  echo!(
    \\Part 1: ${part1.to_str()}
    \\Part 2: ${part2.to_str()}
    \\
  )

  Ok({})
}
