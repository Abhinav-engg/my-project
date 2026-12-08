package com.abhinav.ridanai.data

import com.abhinav.ridanai.R
import com.abhinav.ridanai.data.model.FeedApp
import com.abhinav.ridanai.theme.RidanColors

private const val IdInstagram = "instagram"
private const val PackageInstagram = "com.instagram.android"

private const val IdYouTube = "youtube"
private const val PackageYouTube = "com.google.android.youtube"

private const val IdFacebook = "facebook"
private const val PackageFacebook = "com.facebook.katana"

private const val IdSnapchat = "snapchat"
private const val PackageSnapchat = "com.snapchat.android"

private const val IdX = "x"
private const val PackageX = "com.twitter.android"

object FeedAppsSource {
    val apps: List<FeedApp> = listOf(
        FeedApp(
            id = IdInstagram,
            packageName = PackageInstagram,
            nameRes = R.string.feed_app_instagram_name,
            initialsRes = R.string.feed_app_instagram_initials,
            feedTagRes = R.string.feed_app_instagram_tag,
            lockedLabelRes = R.string.feed_app_instagram_locked,
            usableLabelRes = R.string.feed_app_instagram_usable,
            badgeColor = RidanColors.SoftButter
        ),
        FeedApp(
            id = IdYouTube,
            packageName = PackageYouTube,
            nameRes = R.string.feed_app_youtube_name,
            initialsRes = R.string.feed_app_youtube_initials,
            feedTagRes = R.string.feed_app_youtube_tag,
            lockedLabelRes = R.string.feed_app_youtube_locked,
            usableLabelRes = R.string.feed_app_youtube_usable,
            badgeColor = RidanColors.SoftPeach
        ),
        FeedApp(
            id = IdFacebook,
            packageName = PackageFacebook,
            nameRes = R.string.feed_app_facebook_name,
            initialsRes = R.string.feed_app_facebook_initials,
            feedTagRes = R.string.feed_app_facebook_tag,
            lockedLabelRes = R.string.feed_app_facebook_locked,
            usableLabelRes = R.string.feed_app_facebook_usable,
            badgeColor = RidanColors.SoftSky
        ),
        FeedApp(
            id = IdSnapchat,
            packageName = PackageSnapchat,
            nameRes = R.string.feed_app_snapchat_name,
            initialsRes = R.string.feed_app_snapchat_initials,
            feedTagRes = R.string.feed_app_snapchat_tag,
            lockedLabelRes = R.string.feed_app_snapchat_locked,
            usableLabelRes = R.string.feed_app_snapchat_usable,
            badgeColor = RidanColors.SoftButter
        ),
        FeedApp(
            id = IdX,
            packageName = PackageX,
            nameRes = R.string.feed_app_x_name,
            initialsRes = R.string.feed_app_x_initials,
            feedTagRes = R.string.feed_app_x_tag,
            lockedLabelRes = R.string.feed_app_x_locked,
            usableLabelRes = R.string.feed_app_x_usable,
            badgeColor = RidanColors.White
        )
    )
}
