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

object AddPartnershipSubcontractorRequests extends ServicesConfiguration with CisPerformanceTestBase {

  val getPartnershipNamePage: HttpRequestBuilder =
    http("[get ] What is the partnership name page")
      .get(cisContractorFrontendUrl + "/add/partnership/partnership-name/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipNamePage(partnershipName: String): HttpRequestBuilder =
    http("[post] What is the partnership name page")
      .post(cisContractorFrontendUrl + "/add/partnership/partnership-name/#{flowId}")
      .formParam("value", partnershipName)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddPartnershipAddressPage: HttpRequestBuilder =
    http("[get ] Do you want to add an address for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/check-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddPartnershipAddressPage(option: String): HttpRequestBuilder =
    http("[post] Do you want to add an address for this subcontractor page")
      .post(cisContractorFrontendUrl + "/add/partnership/check-address/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val setPartnershipAddressLookupNormalMode: HttpRequestBuilder =
    http("[get ] Set partnership address lookup normal mode")
      .get(cisContractorFrontendUrl + "/add/partnership/address/#{flowId}")
      .disableFollowRedirect
      .check(status.is(303))
      .check(headerRegex("Location", "(/lookup-address/[^/]+)/").saveAs("addressLookupBase"))

  val getReturnToPartnershipNormalModeFrontendService: HttpRequestBuilder =
    http("[get ] Redirect to partnership frontend service in normal mode")
      .get(cisContractorFrontendUrl + "/add/partnership/address-return/#{flowId}")
      .queryParam("id", "#{id}")
      .check(status.is(303))

  val getAddPartnershipContactDetailsPage: HttpRequestBuilder =
    http("[get ] Do you want to add contact details for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/add-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddPartnershipContactDetailsPage(option: Boolean): HttpRequestBuilder =
    http("[post] Do you want to add contact details for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/add-contact-details/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipContactMethodPage: HttpRequestBuilder =
    http("[get ] What is the contact method for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/select-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipContactMethodPage(contactOption: String): HttpRequestBuilder =
    http("[post] What is the contact method for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/select-contact-details/#{flowId}")
      .formParam("value[0]", contactOption)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipEmailAddressPage: HttpRequestBuilder =
    http("[get ] What is the partnership email address page")
      .get(cisContractorFrontendUrl + "/add/partnership/email-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipEmailAddressPage(email: String): HttpRequestBuilder =
    http("[post] What is the partnership email address page")
      .post(cisContractorFrontendUrl + "/add/partnership/email-address/#{flowId}")
      .formParam("value", email)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipPhoneNumberPage: HttpRequestBuilder =
    http("[get ] What is the partnership phone number page")
      .get(cisContractorFrontendUrl + "/add/partnership/phone-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipPhoneNumberPage(phoneNumber: String): HttpRequestBuilder =
    http("[post] What is the partnership phone number page")
      .post(cisContractorFrontendUrl + "/add/partnership/phone-number/#{flowId}")
      .formParam("value", phoneNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipMobileNumberPage: HttpRequestBuilder =
    http("[get ] What is the partnership mobile number page")
      .get(cisContractorFrontendUrl + "/add/partnership/mobile-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipMobileNumberPage(mobileNumber: String): HttpRequestBuilder =
    http("[post] What is the partnership mobile number page")
      .post(cisContractorFrontendUrl + "/add/partnership/mobile-number/#{flowId}")
      .formParam("value", mobileNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddPartnershipUTRPage: HttpRequestBuilder =
    http("[get ] Does this partnership have a UTR page")
      .get(cisContractorFrontendUrl + "/add/partnership/partnership-has-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddPartnershipUTRPage(option: String): HttpRequestBuilder =
    http("[post] Does this partnership have a UTR page")
      .post(cisContractorFrontendUrl + "/add/partnership/partnership-has-utr/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipUTRPage: HttpRequestBuilder =
    http("[get ] What is the UTR for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/partnership-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipUTRPage(utr: String): HttpRequestBuilder =
    http("[post] What is the UTR for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/partnership-utr/#{flowId}")
      .formParam("value", utr)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getNominatedPartnerName: HttpRequestBuilder =
    http("[get ] Who is the nominated partner for this partnership")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postNominatedPartnerName(nominatedPartnerName: String): HttpRequestBuilder =
    http("[post] Who is the nominated partner for this partnership")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner/#{flowId}")
      .formParam("value", nominatedPartnerName)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddNominatedPartnerUTRPage: HttpRequestBuilder =
    http("[get ] Do you know the UTR for the nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddNominatedPartnerUTRPage(option: String): HttpRequestBuilder =
    http("[post] Do you know the UTR for the nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-utr/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getNominatedPartnerUTRPage: HttpRequestBuilder =
    http("[get ] What is the Self Assessment UTR for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postNominatedPartnerUTRPage(nominatedPartnerUtr: String): HttpRequestBuilder =
    http("[post] What is the Self Assessment UTR for this nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-utr/#{flowId}")
      .formParam("value", nominatedPartnerUtr)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddNominatedPartnerNinoPage: HttpRequestBuilder =
    http("[get ] Do you know the National Insurance number for the nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddNominatedPartnerNinoPage(option: String): HttpRequestBuilder =
    http("[post] Do you know the National Insurance number for the nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-national-insurance-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getNominatedPartnerNinoPage: HttpRequestBuilder =
    http("[get ] What is the National Insurance number for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postNominatedPartnerNinoPage(nominatedPartnerNino: String): HttpRequestBuilder =
    http("[post] What is the National Insurance number for this nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-national-insurance-number/#{flowId}")
      .formParam("value", nominatedPartnerNino)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddNominatedPartnerCrnPage: HttpRequestBuilder =
    http("[get ] Does nominated partner have a company registration number page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-company-registration-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddNominatedPartnerCrnPage(option: String): HttpRequestBuilder =
    http("[post] Does nominated partner have a company registration number page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-has-company-registration-number/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getNominatedPartnerCrnPage: HttpRequestBuilder =
    http("[get ] What is the company registration number for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/nominated-partner-company-registration-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postNominatedPartnerCrnPage(nominatedPartnerCrn: String): HttpRequestBuilder =
    http("[post] What is the company registration number for this nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/nominated-partner-company-registration-number/#{flowId}")
      .formParam("value", nominatedPartnerCrn)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getAddPartnershipWrnPage: HttpRequestBuilder =
    http("[get ] Does this partnership have a works reference number page")
      .get(cisContractorFrontendUrl + "/add/partnership/partnership-has-works-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postAddPartnershipWrnPage(option: String): HttpRequestBuilder =
    http("[post] Does this partnership have a works reference number page")
      .post(cisContractorFrontendUrl + "/add/partnership/partnership-has-works-reference/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipWrnPage: HttpRequestBuilder =
    http("[get ] What is the works reference number for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/partnership-works-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postPartnershipWrnPage(worksRefNumber: String): HttpRequestBuilder =
    http("[post] What is the works reference number for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/partnership-works-reference/#{flowId}")
      .formParam("value", worksRefNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipCheckYourAnswersPage: HttpRequestBuilder =
    http("[get ] Check your answers before adding this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/check-your-answers/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  val postPartnershipCheckYourAnswersPage: HttpRequestBuilder =
    http("[post] Check your answers before adding this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/check-your-answers/#{flowId}")
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipNamePage: HttpRequestBuilder =
    http("[get ] What is the partnership name page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-partnership-name/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipNamePage(partnershipName: String): HttpRequestBuilder =
    http("[post] What is the partnership name page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-partnership-name/#{flowId}")
      .formParam("value", partnershipName)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddPartnershipAddressPage: HttpRequestBuilder =
    http("[get ] Do you want to add an address for this subcontractor page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-check-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddPartnershipAddressPage(option: String): HttpRequestBuilder =
    http("[post] Do you want to add an address for this subcontractor page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-check-address/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val setPartnershipAddressLookupCheckMode: HttpRequestBuilder =
    http("[get ] Set partnership address lookup check mode")
      .get(cisContractorFrontendUrl + "/add/partnership/address/#{flowId}")
      .queryParam("changeRoute", "change")
      .disableFollowRedirect
      .check(status.is(303))
      .check(headerRegex("Location", "(/lookup-address/[^/]+)/").saveAs("addressLookupBase"))

  val getReturnToPartnershipCheckModeFrontendService: HttpRequestBuilder =
    http("[get ] Redirect to partnership frontend service in check mode")
      .get(cisContractorFrontendUrl + "/add/partnership/address-return/change/#{flowId}")
      .queryParam("id", "#{id}")
      .check(status.is(303))

  val getChangePartnershipContactMethodPage: HttpRequestBuilder =
    http("[get ] What is the contact method for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-select-contact-details/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipContactMethodPage(contactOption: String, contactOption2: String): HttpRequestBuilder =
    http("[post] What is the contact method for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-select-contact-details/#{flowId}")
      .formParam("value[1]", contactOption)
      .formParam("value[2]", contactOption2)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipEmailAddressPage: HttpRequestBuilder =
    http("[get ] What is the partnership email address page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-email-address/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipEmailAddressPage(email: String): HttpRequestBuilder =
    http("[post] What is the partnership email address page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-email-address/#{flowId}")
      .formParam("value", email)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipPhoneNumberPage: HttpRequestBuilder =
    http("[get ] What is the partnership phone number page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-phone-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipPhoneNumberPage(phoneNumber: String): HttpRequestBuilder =
    http("[post] What is the partnership phone number page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-phone-number/#{flowId}")
      .formParam("value", phoneNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipMobileNumberPage: HttpRequestBuilder =
    http("[get ] What is the partnership mobile number page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-mobile-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipMobileNumberPage(mobileNumber: String): HttpRequestBuilder =
    http("[post] What is the partnership mobile number page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-mobile-number/#{flowId}")
      .formParam("value", mobileNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddPartnershipUTRPage: HttpRequestBuilder =
    http("[get ] Does this partnership have a UTR page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-partnership-has-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddPartnershipUTRPage(option: String): HttpRequestBuilder =
    http("[post] Does this partnership have a UTR page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-partnership-has-utr/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipUTRPage: HttpRequestBuilder =
    http("[get ] What is the UTR for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-partnership-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipUTRPage(utr: String): HttpRequestBuilder =
    http("[post] What is the UTR for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-partnership-utr/#{flowId}")
      .formParam("value", utr)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeNominatedPartnerName: HttpRequestBuilder =
    http("[get ] Who is the nominated partner for this partnership")
      .get(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeNominatedPartnerName(nominatedPartnerName: String): HttpRequestBuilder =
    http("[post] Who is the nominated partner for this partnership")
      .post(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner/#{flowId}")
      .formParam("value", nominatedPartnerName)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddNominatedPartnerUTRPage: HttpRequestBuilder =
    http("[get ] Do you know the UTR for the nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddNominatedPartnerUTRPage(option: String): HttpRequestBuilder =
    http("[post] Do you know the UTR for the nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-utr/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeNominatedPartnerUTRPage: HttpRequestBuilder =
    http("[get ] What is the Self Assessment UTR for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-utr/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeNominatedPartnerUTRPage(nominatedPartnerUtr: String): HttpRequestBuilder =
    http("[post] What is the Self Assessment UTR for this nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-utr/#{flowId}")
      .formParam("value", nominatedPartnerUtr)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddNominatedPartnerNinoPage: HttpRequestBuilder =
    http("[get ] Do you know the National Insurance number for the nominated partner page")
      .get(
        cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-national-insurance-number/#{flowId}"
      )
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddNominatedPartnerNinoPage(option: String): HttpRequestBuilder =
    http("[post] Do you know the National Insurance number for the nominated partner page")
      .post(
        cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-national-insurance-number/#{flowId}"
      )
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeNominatedPartnerNinoPage: HttpRequestBuilder =
    http("[get ] What is the National Insurance number for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-national-insurance-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeNominatedPartnerNinoPage(nominatedPartnerNino: String): HttpRequestBuilder =
    http("[post] What is the National Insurance number for this nominated partner page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-national-insurance-number/#{flowId}")
      .formParam("value", nominatedPartnerNino)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddNominatedPartnerCrnPage: HttpRequestBuilder =
    http("[get ] Does nominated partner have a company registration number page")
      .get(
        cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-company-registration-number/#{flowId}"
      )
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddNominatedPartnerCrnPage(option: String): HttpRequestBuilder =
    http("[post] Does nominated partner have a company registration number page")
      .post(
        cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-has-company-registration-number/#{flowId}"
      )
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeNominatedPartnerCrnPage: HttpRequestBuilder =
    http("[get ] What is the company registration number for this nominated partner page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-company-registration-number/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeNominatedPartnerCrnPage(nominatedPartnerCrn: String): HttpRequestBuilder =
    http("[post] What is the company registration number for this nominated partner page")
      .post(
        cisContractorFrontendUrl + "/add/partnership/change-nominated-partner-company-registration-number/#{flowId}"
      )
      .formParam("value", nominatedPartnerCrn)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangeAddPartnershipWrnPage: HttpRequestBuilder =
    http("[get ] Does this partnership have a works reference number page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-partnership-has-works-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangeAddPartnershipWrnPage(option: String): HttpRequestBuilder =
    http("[post] Does this partnership have a works reference number page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-partnership-has-works-reference/#{flowId}")
      .formParam("value", option)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getChangePartnershipWrnPage: HttpRequestBuilder =
    http("[get ] What is the works reference number for this partnership page")
      .get(cisContractorFrontendUrl + "/add/partnership/change-partnership-works-reference/#{flowId}")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postChangePartnershipWrnPage(worksRefNumber: String): HttpRequestBuilder =
    http("[post] What is the works reference number for this partnership page")
      .post(cisContractorFrontendUrl + "/add/partnership/change-partnership-works-reference/#{flowId}")
      .formParam("value", worksRefNumber)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getPartnershipSubcontractorAddedPage: HttpRequestBuilder =
    http("[get ] Partnership subcontractor added")
      .get(cisContractorFrontendUrl + "/add/partnership/subcontractor-added/#{flowId}")
      .check(status.is(200))
}
