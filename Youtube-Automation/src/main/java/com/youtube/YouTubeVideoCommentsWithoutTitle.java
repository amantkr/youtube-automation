package com.youtube;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YouTubeVideoCommentsWithoutTitle {

	public static void main(String[] args) throws InterruptedException {
		// Set the path to the ChromeDriver executable (uncomment if necessary)
		// System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

		// Initialize Chrome WebDriver
		WebDriver driver = new ChromeDriver();

		// Set up an explicit wait with increased timeout
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Navigate to YouTube
		driver.get("https://www.youtube.com");

		// Maximize the browser window (optional)
		driver.manage().window().maximize();

		// Find the search box and search for "Java programming videos"
		WebElement searchBox = driver.findElement(By.name("search_query"));
		searchBox.sendKeys("Java programming videos");
		searchBox.sendKeys(Keys.RETURN);

		// Wait for the video results to load
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("video-title")));

		// Find the list of video titles
		List<WebElement> videoLinks = driver.findElements(By.id("video-title"));

		// Ensure videos are found
		if (videoLinks.isEmpty()) {
			System.out.println("No videos found.");
			driver.quit();
			return;
		}

		// Pick a random video from the search results
		Random rand = new Random();
		int randomVideoIndex = rand.nextInt(videoLinks.size());
		WebElement randomVideo = videoLinks.get(randomVideoIndex);

		// Print the title of the selected video
		System.out.println("Playing video: " + randomVideo.getAttribute("title"));

		// Click on the selected video
		randomVideo.click();

		// Wait for the video player to load
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("video")));
		System.out.println("Video player is loaded.");

		// Scroll down multiple times to load comments
		Actions actions = new Actions(driver);
		for (int i = 0; i < 10; i++) {
			actions.sendKeys(Keys.PAGE_DOWN).perform();
			Thread.sleep(1000); // Give time for content to load
			System.out.println("Scrolling down... Attempt: " + (i + 1));
		}

		// Wait for comments section to load
		By commentsSectionLocator = By.xpath("//ytd-comments[@id='comments']");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(commentsSectionLocator));
			System.out.println("Comments section is visible.");
		} catch (Exception e) {
			System.out.println("Failed to load the comments section.");
			driver.quit();
			return;
		}

		// Give extra time for comments to load fully
		Thread.sleep(5000); // Extra delay for comments

		// Find the top comments
		List<WebElement> comments = driver.findElements(By.xpath("//*[@id='content-text']")); //// *[@id=\"content-text\"]
		System.out.println("Found " + comments.size() + " comments.");

		// Print the first 10 comments (or fewer if there are less than 10)
		int commentCount = Math.min(comments.size(), 10);
		for (int i = 0; i < commentCount; i++) {
			System.out.println("Comment " + (i + 1) + ": " + comments.get(i).getText());
		}

		// Close the browser
		driver.quit();
	}
}
