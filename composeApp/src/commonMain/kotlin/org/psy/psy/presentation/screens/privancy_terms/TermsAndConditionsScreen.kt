package org.psy.psy.presentation.screens.privancy_terms

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.presentation.screens.privancy_terms.BodyText
import org.psy.psy.ui.theme.TextPrimary
import org.psy.psy.ui.theme.TextSecondary
import org.psy.psy.ui.theme.BorderGray
import org.psy.psy.ui.theme.LightGray
import org.psy.psy.ui.theme.LightRed
import org.psy.psy.ui.theme.BorderRed
import org.psy.psy.ui.theme.TextRed
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res


@Composable
fun GtcScreen() {
    // A scrollable column for long content
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6)) // bg-gray-100
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "General Terms and Conditions (GTC)",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = TextPrimary,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "for the use of the app ThePsy",
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center,
                        color = TextSecondary,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    // Sections are dynamically added here
                    Section1()
                    SectionDivider()
                    Section2()
                    SectionDivider()
                    Section3()
                    SectionDivider()
                    Section4()
                    SectionDivider()
                    Section5()
                    SectionDivider()
                    Section6()
                    SectionDivider()
                    Section7()
                    SectionDivider()
                    Section8()
                    SectionDivider()
                    Section9()
                    SectionDivider()
                    Section10()
                    SectionDivider()
                    Section11()
                    SectionDivider()
                    Section12()
                    SectionDivider()
                    Section13()
                    SectionDivider()
                    Section14()
                }
            }
        }
    }
}

// Helper composables for consistent styling
@Composable
private fun SectionTitle(number: String, title: String) {
    Text(
        text = "§$number. $title",
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = TextPrimary,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}

@Composable
private fun SubTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = TextPrimary,
        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
    )
}

@Composable
private fun BodyText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = TextSecondary,
        modifier = modifier.padding(top = 4.dp)
    )
}

@Composable
private fun SectionDivider() {
    Divider(modifier = Modifier.padding(vertical = 16.dp), color = BorderGray)
}

// Content broken down into section composables for readability
@Composable
private fun Section1() {
    SectionTitle(number = "1", title = "Scope of application")
    BodyText("These GTC govern the use of the app ThePsy (hereinafter “ThePsy”), which offers psychological counseling and support by qualified professionals.")
    BodyText("This governs your access to and use of our online platform through which psychological counseling is offered (collectively, the “Platform”). This website is owned and operated by ThePsy in Germany (info @thepsy.de). The Platform may be offered or made accessible through multiple websites or applications, whether operated by us and/or by third parties, including but not limited to the thepsy.de website and associated apps.")
    BodyText("By accessing or using the Platform, you agree to be bound by this Agreement. You should read this Agreement carefully before you start using the Platform. If you do not agree with any provision of this Agreement, you must not access the Platform.")
    BodyText("When the terms “we”, “us”, ‘our’ or similar are used in this Agreement, they refer to a company that owns and operates the Platform (the “Company”).")

    // Provider Info Box
    Column(
        modifier = Modifier
            .padding(top = 16.dp)
            .border(width = 2.dp, color = BorderGray, shape = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp))
            .background(LightGray)
            .padding(16.dp)
    ) {
        Text("Provider of the App is:", fontWeight = FontWeight.Bold, color = TextPrimary)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            buildAnnotatedString {
                append("Jennifer Lankes-Penic\nM.Sc. clinical psychologist (Univ. London Met) alternative practitioner for psychotherapy\n")
                append("Zwisäcker 3, 86459 Gessertshausen\ninfo @thepsy.de\n")
                append("Responsible health authority: [Augsburg], license granted on [15.01.2025]\n\n")
                append("Chrysoula Grigoriadou\nDipl. Psychologin\n")
                append("Peter-Rosegger-Str. 4, 85757 Karlsfeld\ninfo @thepsy.de")
            },
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = TextSecondary
        )
    }
}

@Composable
private fun Section2() {
    SectionTitle(number = "2", title = "Therapists and therapeutic services")
    BodyText("The platform serves as an intermediary between users and independent providers of therapeutic services (“therapists”). Depending on the applicable legal situation, these therapists may have different qualifications and professional experience. The provision of therapeutic services (“therapeutic services”) is the sole responsibility of the respective therapist via the platform.")
    SubTitle("Qualifications of therapists")
    BodyText("We require that all therapists offering therapeutic services via the platform are duly registered, trained and experienced professionals. This includes in particular counselors, psychologists, social workers or therapists with a relevant academic degree in the respective field. Each therapist must have at least three years of professional experience and be qualified by the relevant professional or specialist association. Qualification is based on successfully completed training, examinations, further training and practical requirements.")

    // Emergency Info Box
    Column(
        modifier = Modifier
            .padding(top = 16.dp)
            .border(width = 2.dp, color = BorderRed, shape = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp))
            .background(LightRed)
            .padding(16.dp)
    ) {
        SubTitle("Important information for emergencies")
        BodyText("If you are in an acute crisis, are thinking of suicide, are about to harm yourself or others, are in a medical emergency or suspect that another person is in danger, please contact the local emergency services immediately or call the relevant emergency number. You can find an overview of crisis and emergency contacts here:", Modifier.padding(bottom = 8.dp))
        Text("• Germany 112 or 116117\n• Austria 144\n• Switzerland 112\n• United Kingdom 999", color = TextRed, fontSize = 14.sp)
        BodyText("The platform is not designed for use in acute emergencies and the therapists referred through it are not authorized or able to provide help in such situations. If you use the platform despite this notice, you do so at your own risk.")
    }

    SubTitle("No substitute for clinical diagnoses or official evidence")
    BodyText("The platform is not intended to provide medical or clinical diagnoses. It is also not suitable if you require official evidence, approvals or certificates - e.g. for court-ordered therapies or the issuing of certificates for emotional support animals.")
}

@Composable
private fun Section3() {
    SectionTitle(number = "3", title = "Services of the app")
    BodyText("The app offers users the opportunity to arrange and conduct psychological counseling sessions via chat, telephone or video with qualified professionals. The therapist is entitled to respond within 24 hours of receiving your message. Depending on the service package you have booked, you are entitled to one 45-minute session per week. If no appointment is booked or attended within the relevant calendar week, the entitlement to the corresponding session unit expires without substitution. Unused session units cannot be transferred to subsequent weeks or to third parties.")
    BodyText(buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append("Important: ")
        }
        append("This is not medical treatment or emergency assistance. The app does not replace medical or psychotherapeutic therapy in the narrower sense.")
    })
}

@Composable
private fun Section4() {
    SectionTitle(number = "4", title = "User group")
    BodyText("Use of the app is reserved for persons of legal age. The advice is aimed at people with psychological stress in everyday life, not at people with acute crises or serious mental illnesses.")
}

@Composable
private fun Section5() {
    SectionTitle(number = "5", title = "Not a medical product")
    SubTitle("Information on medical devices and digital health applications (DiGA)")
    BodyText("The content, applications and services offered via our platform do not currently constitute a medical device within the meaning of Regulation (EU) 2017/745 on medical devices (MDR) or a certified digital health application (DiGA) within the meaning of Section 33a SGB V. The services offered serve general information and support purposes in the area of mental health and are provided by qualified mental health professionals such as psychologists, psychologists and therapists. However, they do not replace a medical diagnosis, medical treatment or acute psychiatric care.")
}

@Composable
private fun Section6() {
    SectionTitle(number = "6", title = "Conclusion of contract")
    BodyText("A contract for a consultation is concluded as soon as the user books and confirms an appointment via the app. As soon as an appointment has been booked, the withdrawal period no longer applies. Billing is based on the agreed prices, which can be viewed before the booking is made.")
    SectionTitle(number = "6.1", title = "Subscription and membership")
    BodyText("We offer different subscription models where monthly billing applies. The subscription you have selected is automatically renewed for the period booked unless it is terminated in due time before the start of the next billing period, at least one month before the start of the sixmonth and one-year contract periods.")
    SubTitle("Right of withdrawal:")
    BodyText("If you are resident in a country where a statutory withdrawal period applies (e.g. according to § 355 BGB in Germany), you have the right to withdraw from the contract within 14 days of conclusion without giving reasons. in the event of an effective withdrawal, a full refund will be made. If the service has been used before the 14 days by writing in the chat or booking a session, the revocation expires with immediate effect.")
    SubTitle("Cancellation of sessions:")
    BodyText("Cancellation of already agreed session appointments is possible free of charge up to 24 hours before the scheduled appointment at the latest. If the cancellation is made within a period of less than 24 hours before the agreed appointment or if the client does not show up for the appointment without an excuse, we reserve the right to charge a cancellation fee of €20 in addition to the agreed monthly fees. In this case, the entitlement to the session unit of the week in question will be forfeited without replacement.")
}

@Composable
private fun Section7() {
    SectionTitle(number = "7", title = "User account, declarations, conduct and obligations")
    // This could be a Column with numbered items
    BodyText("1. Conclusion of contract and power of representation...")
    BodyText("2. Accuracy and timeliness of information...")
    // ... continue for all points
}

@Composable
private fun Section8() {
    SectionTitle(number = "8", title = "Data protection")
    SubTitle("Data protection and security")
    BodyText("The protection of your personal data and the security of all information that you provide via the platform are our highest priority. Detailed information on our data protection and security measures can be found in our privacy policy at thepsy.com/privacy (“Privacy Policy”).")
}

@Composable
private fun Section9() {
    SectionTitle(number = "9", title = "Liability")
    BodyText("The providers are not liable for damages resulting from improper use of the app. The advice is based on the information provided by the user and does not replace a medical diagnosis.")
}

@Composable
private fun Section10() {
    SectionTitle(number = "10", title = "Intellectual Property")
    BodyText("The platform, the thepsy.de website, and the associated mobile applications (collectively, \"ThePsy Intellectual Property\"), including all content, functionality, designs, and software components, as well as all related rights, titles, and interests—including, without limitation, all copyright, trademark, and other intellectual property rights—are owned by the Company, its licensors, or other authorized third parties.")
}

@Composable
private fun Section11() {
    SectionTitle(number = "11", title = "Third-party content")
    BodyText("The Platform may contain content, products, or services provided or offered by third parties (\"Third-Party Content\"). This includes, but is not limited to, links to external websites, partner content, or advertisements associated with Third-Party Content.")
}

@Composable
private fun Section12() {
    SectionTitle(number = "12", title = "Exclusion of Warranty and Limitation of Liability")
    BodyText("To the fullest extent permitted by law, you hereby indemnify us from any and all claims, demands, or causes of action arising from your use of the Platform or the therapeutic services provided through the Platform. This includes, but is not limited to, any acts, omissions, recommendations, responses, information, advice, or other content of therapists or other third parties available through the Platform. You further agree to indemnify and hold us harmless from any and all third-party claims in connection therewith.")
    SubTitle("Contact and complaints")
    BodyText("For any inquiries, comments, or complaints related to the use of our platform or the services offered, you can contact us at any time by email at support @thepsy.de. We will endeavor to respond to your inquiry within 14 days of receipt.")
}

@Composable
private fun Section13() {
    SectionTitle(number = "13", title = "Changes to the Terms and Conditions")
    BodyText("The providers reserve the right to change these Terms and Conditions at any time. Users will be informed in a timely manner.")
}

@Composable
private fun Section14() {
    SectionTitle(number = "14", title = "Applicable law")
    BodyText("German law applies. The place of jurisdiction is the provider's registered office.")
}

@Composable
private fun BodyText(text: AnnotatedString, modifier: Modifier = Modifier) {
    Text(
        text = text, // Now correctly accepts AnnotatedString
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = TextSecondary,
        modifier = modifier.padding(top = 4.dp),
        fontFamily = FontFamily(Font(Res.font.Inter))
    )
}