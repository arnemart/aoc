import "input.txt" as input : Str

frequencies = |nums|
  nums.fold(Dict.empty(), |d, num|
    d.update(num, |count| match count {
      Ok(n)        => Ok(n + 1)
      Err(Missing) => Ok(1)
    })
  )

keys_sorted_by_val : Dict(U32, U32) -> List(U32)
keys_sorted_by_val = |dict|
  dict
    .to_list()
    .sort_by(|i| i.1)
    .map(|i| i.0)

main! = |_args| {
  by_freq = input
    |> Str.split_on("\n")
    |> List.map(|s| U32.from_str(s) ?? 0)
    |> frequencies
    |> keys_sorted_by_val

  part1 = by_freq.take_last(3).fold(1, U32.times)
  part2 = by_freq.take_first(3).fold(1, U32.times)

  echo!(
    \\Part 1: ${part1.to_str()}
    \\Part 2: ${part2.to_str()}
    \\
  )

  Ok({})
}
