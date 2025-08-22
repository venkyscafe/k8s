while true; do
  tput civis  # Hide cursor
  tput cup 0 0  # Move cursor to top-left
  stdbuf -oL script -q -c "grc -c /usr/share/grc/conf.kubectl kubectl get events -n jenkins2" /dev/null | tail -n 10
  sleep 0.5
done
