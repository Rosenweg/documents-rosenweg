package org.fossify.documents.extensions

import android.app.Activity
import org.fossify.commons.helpers.LICENSE_COMMONMARK
import org.fossify.commons.helpers.LICENSE_COMMONS_CSV
import org.fossify.commons.helpers.LICENSE_JSOUP
import org.fossify.commons.helpers.LICENSE_MAMMOTH
import org.fossify.commons.helpers.LICENSE_PDF_VIEWER
import org.fossify.commons.models.FAQItem
import org.fossify.documents.BuildConfig
import org.fossify.documents.R

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (Compose: RosenwegAbschnitt).
 */
internal fun Activity.launchAbout() {
    val licenses =
        LICENSE_PDF_VIEWER or
            LICENSE_MAMMOTH or
            LICENSE_COMMONMARK or
            LICENSE_JSOUP or
            LICENSE_COMMONS_CSV
    val faqItems = ArrayList<FAQItem>()
    if (resources.getBoolean(org.fossify.commons.R.bool.is_google_play_build)) {
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_2_title_commons,
                text = org.fossify.commons.R.string.faq_2_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_6_title_commons,
                text = org.fossify.commons.R.string.faq_6_text_commons
            )
        )
    }

    startAboutActivity(
        appNameId = R.string.app_name,
        licenseMask = licenses,
        versionName = BuildConfig.VERSION_NAME,
        packageName = packageName,
        repositoryName = "Documents",
        faqItems = faqItems,
        showFAQBeforeMail = false
    )
}
