document.getElementById("voteForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const selectedVote = document.querySelector('input[name="vote"]:checked');
    const result = document.getElementById("result");

    if (!selectedVote) {
        result.textContent = "❌ Please select a candidate.";
        result.style.color = "#ff6b6b";
        return;
    }

    result.textContent = `✅ Your vote for "${selectedVote.value}" has been recorded.`;
    result.style.color = "#7CFF7C";
});