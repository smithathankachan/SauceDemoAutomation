# SaucedemoProject

This is a Selenium-based Java project (Maven) located at C:\Users\HP\eclipse-workspace\selenium\SaucedemoProject\.

How to push this project to GitHub (using cmd.exe):

1. Open cmd.exe and run these commands from the project root:

```cmd
cd C:\Users\HP\eclipse-workspace\selenium\SaucedemoProject
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/<your-username>/SaucedemoProject.git
git push -u origin main
```

Replace the remote URL above with your repository URL. For HTTPS push, use a GitHub Personal Access Token (PAT) when prompted for a password. For SSH, use the SSH repo URL (git@github.com:your-username/SaucedemoProject.git) and ensure your SSH key is added to GitHub.

Eclipse (EGit) alternative:
- Right-click project -> Team -> Share Project... -> Git -> Use or create repository in parent folder -> Finish
- Commit: Team -> Commit...
- Push: Team -> Remote -> Push...

If you want, provide your GitHub repo URL and I will give the exact commands to run, or step you through creating a PAT.
