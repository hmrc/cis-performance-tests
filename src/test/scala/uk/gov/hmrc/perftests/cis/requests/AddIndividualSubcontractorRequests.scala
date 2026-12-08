/*
 * Copyright 2023 HM Revenue & Customs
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

object AddIndividualSubcontractorRequests extends ServicesConfiguration with CisPerformanceTestBase {

  val getAddSubcontractor: HttpRequestBuilder =
    http("[get ] Contractor Frontend")
      .get(cisContractorFrontendUrl)
      .check(status.is(303))

  val getWhatTypeOfSubcontractorAreYouAdding: HttpRequestBuilder =
    http("[get ] What type of subcontractor are you adding page")
      .get(cisContractorFrontendUrl + "/add/type-of-subcontractor/start/800")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postWhatTypeOfSubcontractorAreYouAdding(option: String): HttpRequestBuilder =
    http("[post] What type of subcontractor are you adding page")
      .post(cisContractorFrontendUrl + "/add/type-of-subcontractor/start/800")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))
      .check(headerRegex("Location", "/([^/]+)$").saveAs("flowId"))

  val getAddName: HttpRequestBuilder =
    http("[get ] Which names do you want to add for this subcontractor page")
      .get(cisContractorFrontendUrl + "/add/names/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddName(option: String): HttpRequestBuilder =
    http("[post] Which names do you want to add for this subcontractor page")
      .post(cisContractorFrontendUrl + "/add/names/#{flowId}")
      .formParam("value[1]", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getTradingName: HttpRequestBuilder =
    http("[get ] What is the subcontractor's trading name page")
      .get(cisContractorFrontendUrl + "/add/trading-name/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postTradingName(name: String): HttpRequestBuilder =
    http("[post] What is the subcontractor's trading name page")
      .post(cisContractorFrontendUrl + "/add/trading-name/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddIndividualAddressPage: HttpRequestBuilder =
    http("[get ] Do You Want To Add The Individual's Address page")
      .get(cisContractorFrontendUrl + "/add/check-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddIndividualAddressPage(option: String): HttpRequestBuilder =
    http("[post] Do You Want To Add The Individual's Address page")
      .post(cisContractorFrontendUrl + "/add/check-address/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val setIndividualAddressLookupNormalMode: HttpRequestBuilder =
    http("[get ] Set individual address lookup normal mode")
      .get(cisContractorFrontendUrl + "/add/address/#{flowId}")
      .disableFollowRedirect
      .check(status.is(303))
      .check(headerRegex("Location", "(/lookup-address/[^/]+)/").saveAs("addressLookupBase"))

  val getReturnToIndividualNormalModeFrontendService: HttpRequestBuilder =
    http("[get ] Redirect to individual frontend service in normal mode")
      .get(cisContractorFrontendUrl + "/add/address-return/#{flowId}")
      .queryParam("id", "#{id}")
      .check(status.is(303))

  val getAddIndividualNinoPage: HttpRequestBuilder =
    http("[get ] Do You Have A National Insurance Number page")
      .get(cisContractorFrontendUrl + "/add/check-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddIndividualNinoPage(option: String): HttpRequestBuilder =
    http("[post] Do You Have A National Insurance page")
      .post(cisContractorFrontendUrl + "/add/check-national-insurance-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualNinoPage: HttpRequestBuilder =
    http("[get ] What Is The Individual's National Insurance Number page")
      .get(cisContractorFrontendUrl + "/add/national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualNinoPage(name: String): HttpRequestBuilder =
    http("[post] What Is The Individual's National Insurance Number page")
      .post(cisContractorFrontendUrl + "/add/national-insurance-number/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddIndividualUtrPage: HttpRequestBuilder =
    http("[get ] Do You Have A Unique Taxpayer Reference page")
      .get(cisContractorFrontendUrl + "/add/check-unique-taxpayer-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddIndividualUtrPage(option: String): HttpRequestBuilder =
    http("[post] Do You Have A Unique Taxpayer Reference page")
      .post(cisContractorFrontendUrl + "/add/check-unique-taxpayer-reference/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualUtrPage: HttpRequestBuilder =
    http("[get ] What Is The Individual's Unique Taxpayer Reference page")
      .get(cisContractorFrontendUrl + "/add/unique-taxpayer-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualUtrPage(utr: String): HttpRequestBuilder =
    http("[post] What Is The Individual's Unique Taxpayer Reference page")
      .post(cisContractorFrontendUrl + "/add/unique-taxpayer-reference/#{flowId}")
      .formParam("value", utr)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddIndividualWrnPage: HttpRequestBuilder =
    http("[get ] Do You Have A Works Reference Number page")
      .get(cisContractorFrontendUrl + "/add/check-works-reference-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddIndividualWrnPage(option: String): HttpRequestBuilder =
    http("[post] Do You Have A Works Reference Number page")
      .post(cisContractorFrontendUrl + "/add/check-works-reference-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualWrnPage: HttpRequestBuilder =
    http("[get ] What Is The Works Reference Number page")
      .get(cisContractorFrontendUrl + "/add/works-reference-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualWrnPage(name: String): HttpRequestBuilder =
    http("[post] What Is The Works Reference Number page")
      .post(cisContractorFrontendUrl + "/add/works-reference-number/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddIndividualContactDetailsPage: HttpRequestBuilder =
    http("[get ] Do you want to add contact details for this individual page")
      .get(cisContractorFrontendUrl + "/add/add-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddIndividualContactDetailsPage(option: String): HttpRequestBuilder =
    http("[post] Do you want to add contact details for this individual page")
      .post(cisContractorFrontendUrl + "/add/add-contact-details/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualEmailAddressPage: HttpRequestBuilder =
    http("[get ] What is the individual email address page")
      .get(cisContractorFrontendUrl + "/add/email-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualEmailAddressPage(email: String): HttpRequestBuilder =
    http("[post] What is the individual email address page")
      .post(cisContractorFrontendUrl + "/add/email-address/#{flowId}")
      .formParam("value", email)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualPhoneNumberPage: HttpRequestBuilder =
    http("[get ] What is the individual phone number page")
      .get(cisContractorFrontendUrl + "/add/phone-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualPhoneNumberPage(phoneNumber: String): HttpRequestBuilder =
    http("[post] What is the individual phone number page")
      .post(cisContractorFrontendUrl + "/add/phone-number/#{flowId}")
      .formParam("value", phoneNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualMobileNumberPage: HttpRequestBuilder =
    http("[get ] What is the individual mobile number page")
      .get(cisContractorFrontendUrl + "/add/mobile-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postIndividualMobileNumberPage(mobileNumber: String): HttpRequestBuilder =
    http("[post] What is the individual mobile number page")
      .post(cisContractorFrontendUrl + "/add/mobile-number/#{flowId}")
      .formParam("value", mobileNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualCheckYourAnswersPage: HttpRequestBuilder =
    http("[get ] Check your answers before adding this individual page")
      .get(cisContractorFrontendUrl + "/add/check-your-answers/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postIndividualCheckYourAnswersPage: HttpRequestBuilder =
    http("[post] Check your answers before adding this individual page")
      .post(cisContractorFrontendUrl + "/add/check-your-answers/#{flowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeTradingNamePage: HttpRequestBuilder =
    http("[get ] Change What Is The Individual's Trading Name page")
      .get(cisContractorFrontendUrl + "/add/change-trading-name/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeTradingNamePage(name: String): HttpRequestBuilder =
    http("[post] Change What Is The Individual's Trading Name page")
      .post(cisContractorFrontendUrl + "/add/change-trading-name/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddNamesPage: HttpRequestBuilder =
    http("[get ] ChangeWhich names do you want to add for this subcontractor page")
      .get(cisContractorFrontendUrl + "/add/change-names/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddNamesPage(option: String): HttpRequestBuilder =
    http("[post] Change Which names do you want to add for this subcontractor page")
      .post(cisContractorFrontendUrl + "/add/change-names/#{flowId}")
      .formParam("value[0]", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualNamePage: HttpRequestBuilder =
    http("[get ] Change What Is The Individual's Name page")
      .get(cisContractorFrontendUrl + "/add/change-name/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualNamePage(first: String, middle: String, last: String): HttpRequestBuilder =
    http("[post] Change What Is The Individual's Name page")
      .post(cisContractorFrontendUrl + "/add/change-name/#{flowId}")
      .formParam("firstName", first)
      .formParam("middleName", middle)
      .formParam("lastName", last)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val setIndividualAddressLookupCheckMode: HttpRequestBuilder =
    http("[get ] Set individual address lookup check mode")
      .get(cisContractorFrontendUrl + "/add/address/#{flowId}")
      .queryParam("changeRoute", "change")
      .disableFollowRedirect
      .check(status.is(303))
      .check(headerRegex("Location", "(/lookup-address/[^/]+)/").saveAs("addressLookupBase"))

  val getReturnToIndividualCheckModeFrontendService: HttpRequestBuilder =
    http("[get ] Redirect to individual frontend service in check mode")
      .get(cisContractorFrontendUrl + "/add/address-return/change/#{flowId}")
      .queryParam("id", "#{id}")
      .check(status.is(303))

  val getChangeAddIndividualAddressPage: HttpRequestBuilder =
    http("[get ] Change Do You Want To Add The Individual's Address page")
      .get(cisContractorFrontendUrl + "/add/change-check-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddIndividualAddressPage(option: String): HttpRequestBuilder =
    http("[post] Change Do You Want To Add The Individual's Address page")
      .post(cisContractorFrontendUrl + "/add/change-check-address/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddIndividualContactDetailsPage: HttpRequestBuilder =
    http("[get ] Change do you want to add contact details for this individual page")
      .get(cisContractorFrontendUrl + "/add/change-add-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddIndividualContactDetailsPage(option: String): HttpRequestBuilder =
    http("[post] Change do you want to add contact details for this individual page")
      .post(cisContractorFrontendUrl + "/add/change-add-contact-details/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualContactMethodPage: HttpRequestBuilder =
    http("[get ] Change which contact details do you want to add for this individual page")
      .get(cisContractorFrontendUrl + "/add/change-select-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualContactMethodPage(contactOption: String): HttpRequestBuilder =
    http("[post] Change which contact details do you want to add for this individual page")
      .post(cisContractorFrontendUrl + "/add/change-select-contact-details/#{flowId}")
      .formParam("value[2]", contactOption)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualEmailAddressPage: HttpRequestBuilder =
    http("[get ] What is the individual email address page")
      .get(cisContractorFrontendUrl + "/add/change-email-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualEmailAddressPage(email: String): HttpRequestBuilder =
    http("[post] What is the individual email address page")
      .post(cisContractorFrontendUrl + "/add/change-email-address/#{flowId}")
      .formParam("value", email)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualPhoneNumberPage: HttpRequestBuilder =
    http("[get ] What is the individual phone number page")
      .get(cisContractorFrontendUrl + "/add/change-phone-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualPhoneNumberPage(phoneNumber: String): HttpRequestBuilder =
    http("[post] What is the individual phone number page")
      .post(cisContractorFrontendUrl + "/add/change-phone-number/#{flowId}")
      .formParam("value", phoneNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualMobileNumberPage: HttpRequestBuilder =
    http("[get ] What is the individual mobile number page")
      .get(cisContractorFrontendUrl + "/add/change-mobile-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualMobileNumberPage(mobileNumber: String): HttpRequestBuilder =
    http("[post] What is the individual mobile number page")
      .post(cisContractorFrontendUrl + "/add/change-mobile-number/#{flowId}")
      .formParam("value", mobileNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualNinoPage: HttpRequestBuilder =
    http("[get ] Change What Is The Individual's National Insurance Number page")
      .get(cisContractorFrontendUrl + "/add/change-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualNinoPage(name: String): HttpRequestBuilder =
    http("[post] Change What Is The Individual's National Insurance Number page")
      .post(cisContractorFrontendUrl + "/add/change-national-insurance-number/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddIndividualNinoPage: HttpRequestBuilder =
    http("[get ] Change Do You Have A National Insurance Number page")
      .get(cisContractorFrontendUrl + "/add/change-check-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddIndividualNinoPage(option: String): HttpRequestBuilder =
    http("[post] Change Do You Have A National Insurance page")
      .post(cisContractorFrontendUrl + "/add/change-check-national-insurance-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualUtrPage: HttpRequestBuilder =
    http("[get ] Change What Is The Individual's Unique Taxpayer Reference page")
      .get(cisContractorFrontendUrl + "/add/change-unique-taxpayer-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualUtrPage(name: String): HttpRequestBuilder =
    http("[post] Change What Is The Individual's Unique Taxpayer Reference page")
      .post(cisContractorFrontendUrl + "/add/change-unique-taxpayer-reference/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddIndividualUtrPage: HttpRequestBuilder =
    http("[get ] Change Do You Have A Unique Taxpayer Reference page")
      .get(cisContractorFrontendUrl + "/add/change-check-unique-taxpayer-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddIndividualUtrPage(option: String): HttpRequestBuilder =
    http("[post] Change Do You Have A Unique Taxpayer Reference page")
      .post(cisContractorFrontendUrl + "/add/change-check-unique-taxpayer-reference/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeIndividualWrnPage: HttpRequestBuilder =
    http("[get ] Change What Is The Works Reference Number page")
      .get(cisContractorFrontendUrl + "/add/change-works-reference-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeIndividualWrnPage(name: String): HttpRequestBuilder =
    http("[post] Change What Is The Works Reference Number page")
      .post(cisContractorFrontendUrl + "/add/change-works-reference-number/#{flowId}")
      .formParam("value", name)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddIndividualWrnPage: HttpRequestBuilder =
    http("[get ] Change Do You Have A Works Reference Number page")
      .get(cisContractorFrontendUrl + "/add/change-check-works-reference-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddIndividualWrnPage(option: String): HttpRequestBuilder =
    http("[post] Change Do You Have A Works Reference Number page")
      .post(cisContractorFrontendUrl + "/add/change-check-works-reference-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getIndividualSubcontractorAddedPage: HttpRequestBuilder =
    http("[get ] Individual subcontractor Added")
      .get(cisContractorFrontendUrl + "/add/individual/subcontractor-added/#{flowId}")
      .check(status.is(200))
}
