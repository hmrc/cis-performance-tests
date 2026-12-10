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

object VerifySubcontractorRequests extends ServicesConfiguration with CisPerformanceTestBase {

  def getVerifySubcontractor(cisId: String): HttpRequestBuilder =
    http("[get ] Verify Subcontractors")
      .get(cisContractorFrontendUrl + s"/verify/newest/start/$cisId")
      .check(status.is(303))
      .check(headerRegex("Location", "/([^/]+)$").saveAs("parentFlowId"))

  val getVerifyWhichSubcontractorPage: HttpRequestBuilder =
    http("[get ] Which subcontractors to Verify page")
      .get(cisContractorFrontendUrl + "/verify/select-subcontractors-to-verify/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input.govuk-checkboxes__input", "value").findAll.saveAs("checkboxValues"))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postVerifyWhichSubcontractorPage(): HttpRequestBuilder =
    http("[post] Which subcontractors to Verify page")
      .post(cisContractorFrontendUrl + "/verify/select-subcontractors-to-verify/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .formParam("value[4]", "#{checkboxValues(4)}")
      .check(status.is(303))

  val getReverifyExistingSubcontractorPage: HttpRequestBuilder =
    http("[get ] Reverify existing subcontractors")
      .get(cisContractorFrontendUrl + "/verify/reverify-existing-subcontractors/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postReverifyExistingSubcontractorPage(): HttpRequestBuilder =
    http("[post] Reverify existing subcontractors")
      .post(cisContractorFrontendUrl + "/verify/reverify-existing-subcontractors/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .formParam("value", "true")
      .check(status.is(303))

  val getReverifySelectSubcontractorPage: HttpRequestBuilder =
    http("[get ] Which subcontractors to ReVerify page")
      .get(cisContractorFrontendUrl + "/verify/select-subcontractors-to-reverify/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input.govuk-checkboxes__input", "value").findAll.saveAs("checkboxValues"))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postReverifySelectSubcontractorPage(): HttpRequestBuilder =
    http("[post] Which subcontractors to ReVerify page")
      .post(cisContractorFrontendUrl + "/verify/select-subcontractors-to-reverify/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .formParam("value[]", "1")
      .check(status.is(303))

  val getCurrentSubcontractorsToVerify: HttpRequestBuilder =
    http("[get ] Current subcontractors batch to verify request")
      .get(cisContractorFrontendUrl + "/verify/current/#{parentFlowId}")
      .check(status.is(303))

  val getModifyVerificationBatch: HttpRequestBuilder =
    http("[get ] Modify verification batch for subcontractors")
      .get(cisContractorFrontendUrl + "/verify/verification-batch/modify/#{parentFlowId}")
      .check(status.is(303))

  val getCreateVerificationBatch: HttpRequestBuilder =
    http("[get ] Create verification batch for subcontractors")
      .get(cisContractorFrontendUrl + "/verify/verification-batch-create")
      .check(status.is(303))

  val getCheckVerificationBatchReadiness: HttpRequestBuilder =
    http("[get ] Check Verification Batch Readiness")
      .get(cisContractorFrontendUrl + "/verify/check-verification-batch-readiness/#{parentFlowId}")
      .check(status.is(303))

  val getVerifyEmailConfirmationPage: HttpRequestBuilder =
    http("[get ] Want email confirmation of this verification request page")
      .get(cisContractorFrontendUrl + "/verify/confirmation-email-stored/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postVerifyEmailConfirmationPage(option: String): HttpRequestBuilder =
    http("[post] Want email confirmation of this verification request page")
      .post(cisContractorFrontendUrl + "/verify/confirmation-email-stored/#{parentFlowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getVerifyEnterEmailConfirmationPage: HttpRequestBuilder =
    http("[get ] What email address for confirmation for verification request")
      .get(cisContractorFrontendUrl + "/verify/enter-confirmation-email/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postVerifyEnterEmailConfirmationPage(email: String): HttpRequestBuilder =
    http("[post] What email address for confirmation for verification request")
      .post(cisContractorFrontendUrl + "/verify/enter-confirmation-email/#{parentFlowId}")
      .formParam("value", email)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getVerificationCheckYourAnswersPage: HttpRequestBuilder =
    http("[get ] Get Verification Check your answers page")
      .get(cisContractorFrontendUrl + "/verify/check-your-answers/#{parentFlowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postVerificationCheckYourAnswersPage: HttpRequestBuilder =
    http("[post] Post Verification Check your answers")
      .post(cisContractorFrontendUrl + "/verify/check-your-answers/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getSubmittingVerificationRequestPage: HttpRequestBuilder =
    http("[get ] Get submitting verification page")
      .get(cisContractorFrontendUrl + "/verify/submitting-verification-request/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getVerificationPollingPage: HttpRequestBuilder =
    http("[get ] Polling verification page")
      .get(cisContractorFrontendUrl + "/verify/polling/#{parentFlowId}")
      .check(status.is(200))

  val postVerificationPollingPage: HttpRequestBuilder =
    http("[post] Polling verification page")
      .get(cisContractorFrontendUrl + "/verify/polling/#{parentFlowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .disableFollowRedirect
      .check(status.in(200, 303).saveAs("pollStatus"))

  val getVerificationRequestSubmittedPage: HttpRequestBuilder =
    http("[get ] Get Verification request submitted page")
      .get(cisContractorFrontendUrl + "/verify/verification-request-submitted/#{parentFlowId}")
      .check(status.is(200))
}
