/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.perftests.cis.requests

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.http.request.builder.HttpRequestBuilder
import uk.gov.hmrc.performance.conf.ServicesConfiguration

object AmendedReturnRequests extends ServicesConfiguration with CisPerformanceTestBase {

  def getWhichTaxYearToView(cisId: String): HttpRequestBuilder =
    http("[get ] Which tax year do you want to view?")
      .get(cisManageFrontendUrl + s"/history/$cisId/view-tax-year-submission-history")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhichTaxYearToView(cisId: String, option: String): HttpRequestBuilder =
    http("[post] Which tax year do you want to view?")
      .post(cisManageFrontendUrl + s"/history/$cisId/view-tax-year-submission-history")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  def getMonthlyReturnHistoryForAllTaxYears(cisId: String): HttpRequestBuilder =
    http("[get ] Monthly return history for all tax years")
      .get(cisManageFrontendUrl + s"/history/$cisId/monthly-return-history-all-tax-years")
      .check(status.is(200))

  def getConfirmAmendmentRedirect(cisId: String, year: String, month: String): HttpRequestBuilder =
    http("[get ] Confirm amendment handoff redirect")
      .get(cisManageFrontendUrl + s"/history/$cisId/amend/$year/$month")
      .check(status.is(303))
      .check(headerRegex("Location", "[?&]handoffId=([^&]+)").saveAs("id"))

  val getWhichTaxYearToViewFromSession: HttpRequestBuilder =
    http("[get ] Which tax year do you want to view?")
      .get(session =>
        cisManageFrontendUrl + "/history/" + UserData.forUser(session)._2 + "/view-tax-year-submission-history"
      )
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhichTaxYearToViewFromSession(option: String): HttpRequestBuilder =
    http("[post] Which tax year do you want to view?")
      .post(session =>
        cisManageFrontendUrl + "/history/" + UserData.forUser(session)._2 + "/view-tax-year-submission-history"
      )
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getMonthlyReturnHistoryForAllTaxYearsFromSession: HttpRequestBuilder =
    http("[get ] Monthly return history for all tax years")
      .get(session =>
        cisManageFrontendUrl + "/history/" + UserData.forUser(session)._2 + "/monthly-return-history-all-tax-years"
      )
      .check(status.is(200))

  def getConfirmAmendmentRedirectFromSession(year: String, month: String): HttpRequestBuilder =
    http("[get ] Confirm amendment handoff redirect")
      .get(session => cisManageFrontendUrl + "/history/" + UserData.forUser(session)._2 + s"/amend/$year/$month")
      .check(status.is(303))
      .check(headerRegex("Location", "[?&]handoffId=([^&]+)").saveAs("id"))

  val getConfirmAmendmentPage: HttpRequestBuilder =
    http("[get ] Confirm amendment page")
      .get(cisFrontendUrl + "/manage-cis-return/amend-monthly-return/confirm-amendments/multi-tab")
      .queryParam("handoffId", "#{id}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postConfirmAmendmentNilPage: HttpRequestBuilder =
    http("[post] Confirm amendment page")
      .post(cisFrontendUrl + "/manage-cis-return/amend-monthly-return/confirm-amendments/multi-tab")
      .queryParam("handoffId", "#{id}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))
      .check(headerRegex("Location", "/what-do-you-want-to-amend-nil/([^/?]+)").saveAs("flowId"))

  val postConfirmAmendmentStandardPage: HttpRequestBuilder =
    http("[post] Confirm amendment page")
      .post(cisFrontendUrl + "/manage-cis-return/amend-monthly-return/confirm-amendments/multi-tab")
      .queryParam("handoffId", "#{id}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))
      .check(headerRegex("Location", "/what-do-you-want-to-amend-standard/([^/?]+)").saveAs("standardFlowId"))

  val getWhatDoYouWantToAmendNilReturn: HttpRequestBuilder =
    http("[get ] What do you want to amend? (Nil -> Standard)")
      .get(cisFrontendUrl + "/amend-monthly-return/what-do-you-want-to-amend-nil/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhatDoYouWantToAmendNilReturn(option: String): HttpRequestBuilder =
    http("[get ] What do you want to amend? (Nil -> Standard)")
      .post(cisFrontendUrl + "/amend-monthly-return/what-do-you-want-to-amend-nil/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getWhatDoYouWantToAmendStandardReturn: HttpRequestBuilder =
    http("[get ] What do you want to amend? (Standard -> Nil)")
      .get(cisFrontendUrl + "/amend-monthly-return/what-do-you-want-to-amend-standard/#{standardFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhatDoYouWantToAmendStandardReturn(option: String): HttpRequestBuilder =
    http("[get ] What do you want to amend? (Standard -> Nil)")
      .post(cisFrontendUrl + "/amend-monthly-return/what-do-you-want-to-amend-standard/#{standardFlowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getWhichSubcontractorDoYouWantToAdd: HttpRequestBuilder =
    http("[get ] What do you want to amend?")
      .get(cisFrontendUrl + "/amend-monthly-return/which-subcontractors-to-add/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postWhichSubcontractorDoYouWantToAdd: HttpRequestBuilder =
    http("[get ] What do you want to amend?")
      .post(cisFrontendUrl + "/amend-monthly-return/which-subcontractors-to-add/#{flowId}")
      .formParam("value[]", "31001")
      .formParam("value[]", "31275")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val returnToMonthlyReturnLandingPageRedirect: HttpRequestBuilder =
    http("[get ] Return to monthly return landing page redirect")
      .get(cisFrontendUrl + "/monthly-return/manage-cis-return")
      .check(status.is(303))

  val getReturnToLandingPage: HttpRequestBuilder =
    http("[get ] Manage your CIS return")
      .get(cisManageFrontendUrl + "/manage-cis-return/800")
      .queryParam("contractorName", "PAL-355 Scheme")
      .check(status.is(200))

  val getReturnToLandingPageFromSession: HttpRequestBuilder =
    http("[get ] Manage your CIS return")
      .get(session => cisManageFrontendUrl + "/manage-cis-return/" + UserData.forUser(session)._2)
      .queryParam("contractorName", "PAL-355 Scheme")
      .check(status.is(200))

  val getWantToAmendStandardToNil: HttpRequestBuilder =
    http("[get ] Are you sure you want to amend this return to a nil return?")
      .get(cisFrontendUrl + "/amend-monthly-return/are-you-sure-you-want-to-amend/#{standardFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWantToAmendStandardToNil(option: String): HttpRequestBuilder =
    http("[post] Are you sure you want to amend this return to a nil return?")
      .post(cisFrontendUrl + "/amend-monthly-return/are-you-sure-you-want-to-amend/#{standardFlowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAmendSubmitInactivityRequest: HttpRequestBuilder =
    http("[get ] Submit amend inactivity request page")
      .get(cisFrontendUrl + "/monthly-return/submit-inactivity-request/#{standardFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAmendSubmitInactivityRequest(option: String): HttpRequestBuilder =
    http("[post] Submit Amend inactivity request page")
      .post(cisFrontendUrl + "/monthly-return/submit-inactivity-request/#{standardFlowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAmendDoYouWantConfirmationByEmailThatThisReturnHasBeenSuccessfullySubmitted: HttpRequestBuilder =
    http("[get ] Amend: Do you want confirmation by email that this return has been successfully submitted page")
      .get(cisFrontendUrl + "/monthly-return/do-you-want-email-confirmation/#{standardFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAmendDoYouWantConfirmationByEmailThatThisReturnHasBeenSuccessfullySubmitted(
    option: String
  ): HttpRequestBuilder =
    http("[post] Amend: Do you want confirmation by email that this return has been successfully submitted page")
      .post(cisFrontendUrl + "/monthly-return/do-you-want-email-confirmation/#{standardFlowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAmendDeclarationPage: HttpRequestBuilder =
    http("[get ] Amend Declaration page")
      .get(cisFrontendUrl + "/monthly-return/declaration-no-payments-made/#{standardFlowId}")
      .check(status.is(200))

  val postAmendDeclarationPage: HttpRequestBuilder =
    http("[post] Amend Declaration page")
      .get(cisFrontendUrl + "/monthly-return/declaration-no-payments-made/continue/#{standardFlowId}")
      .check(status.is(303))

  val getAmendCheckYourAnswersBeforeSubmittingYourReturn: HttpRequestBuilder =
    http("[get ] Amend Check your answers before submitting your return page")
      .get(cisFrontendUrl + "/monthly-return/check-your-answers/#{standardFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postAmendCheckYourAnswersBeforeSubmittingYourReturn: HttpRequestBuilder =
    http("[post] Amend Check your answers before submitting your return page")
      .post(cisFrontendUrl + "/monthly-return/check-your-answers/#{standardFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val postAmendSubmissionSendPage: HttpRequestBuilder =
    http("[post] Amend Submission Sending page")
      .get(cisFrontendUrl + "/monthly-return/submission-send/#{standardFlowId}")
      .check(status.is(303))
}
