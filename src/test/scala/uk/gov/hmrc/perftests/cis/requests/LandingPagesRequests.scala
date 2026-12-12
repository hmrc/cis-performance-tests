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

object UserData {
  private val LoginIds = Array(
    ("EZ00100", "1"),
    ("EZ10800", "800")
  )

  // same virtual user -> same index, for the whole journey
  def forUser(session: Session): (String, String) =
    LoginIds((session.userId % LoginIds.length).toInt)
}

object LandingPagesRequests extends ServicesConfiguration with CisPerformanceTestBase {

  val getManageFrontend: HttpRequestBuilder =
    http("[get ] Manage Frontend")
      .get(cisManageFrontendUrl)
      .check(status.is(303))

  val getSignIntoCISPage: HttpRequestBuilder =
    http("[get ] Construction Industry Scheme (CIS) page")
      .get(cisManageFrontendUrl + "/sign-into-cis")
      .check(status.is(200))

  val getSignIntoCISRouting: HttpRequestBuilder =
    http("[get ] CIS routing")
      .get(cisManageFrontendUrl + "/sign-into-cis-routing")
      .check(status.is(303))

  val getCisReturnDashboardPage: HttpRequestBuilder =
    http("[get ] CIS return dashboard page")
      .get(cisManageFrontendUrl + "/org/manage-construction-industry-scheme-account")
      .check(status.is(200))

  val getClickManageCISReturnLink: HttpRequestBuilder =
    http("[get ] Manage your CIS return")
      .get(cisManageFrontendUrl + "/org/manage-construction-industry-scheme-account/target/manageYourCisReturn")
      .check(status.is(303))

  val getClickSubcontractorsLink: HttpRequestBuilder =
    http("[get ] Click subcontractors link")
//      note that this 'get' 303 works
      .get(cisManageFrontendUrl + "/org/manage-construction-industry-scheme-account/target/subcontractors")
      .check(status.is(303))

  def getManageYourCISReturnSubcontractorPage(cisID: String): HttpRequestBuilder =
    http("[get ] Manage your CIS return subcontractor page")
      .get(cisManageFrontendUrl + s"/manage-subcontractors/$cisID")
      .check(status.is(200))

  val getRetrieveClientList: HttpRequestBuilder =
    http("[get ] Retrieve Client List")
      .get(cisManageFrontendUrl + "/agent/retrieve-client-list")
      .check(status.is(200))

  val getStartRetrieveClientList: HttpRequestBuilder =
    http("[get ] Start Retrieve Client List")
      .get(cisManageFrontendUrl + "/agent/retrieve-client-list/start")
      .check(status.is(303))

  val getStartFileMonthlyCISReturnsUnfilteredListPage: HttpRequestBuilder =
    http("[get ] Start your client list page")
      .get(cisManageFrontendUrl + "/agent/your-clients/start")
      .check(status.is(303))

  val getFileMonthlyCISReturnsUnfilteredListPage: HttpRequestBuilder =
    http("[get ] Your client list page")
      .get(cisManageFrontendUrl + "/agent/your-clients")
      .check(status.is(200))
      .check(css("input[name=csrfToken]", "value").saveAs("csrfToken"))

  def postFileMonthlyCISReturnsSearchPage(searchBy: String): HttpRequestBuilder =
    http("[post] Search for client page")
      .post(cisManageFrontendUrl + "/agent/your-clients")
      .formParam("searchBy", searchBy)
      .formParam("searchFilter", session => UserData.forUser(session)._1)
      .formParam("csrfToken", f"#{csrfToken}")
      .check(status.is(303))

  val getClientFilteredViewFileMonthlyCISReturnPage: HttpRequestBuilder =
    http("[get ] Client filtered view File monthly CIS returns page")
      .get(cisManageFrontendUrl + "/agent/your-clients")
      .check(status.is(200))

  val getClientFilteredViewRedirect: HttpRequestBuilder =
    http("[get ] Client filtered view redirect")
      .get(cisManageFrontendUrl + "/agent/your-clients/start")
      .check(status.is(303))

  val getClientCisReturnDashboardPage: HttpRequestBuilder =
    http("[get ] Client CIS Return Dashboard for UHD Contractor Control Group page")
      .get(session =>
        cisManageFrontendUrl + "/agent/manage-construction-industry-scheme-account/" + UserData.forUser(session)._2
      )
      .check(status.is(200))

  val getRedirectManageCISReturnPage: HttpRequestBuilder =
    http("[get ] Click Manage CIS Return link on Client CIS Return Dashboard for UHD Contractor Control Group page")
//      note that this 'get' 303 works
      .get(session =>
        cisManageFrontendUrl + "/agent/manage-construction-industry-scheme-account/" + UserData
          .forUser(session)
          ._2 + "/target/manageYourCisReturn"
      )
      .check(status.is(303))

  val getManageYourCISReturnPageFromSession: HttpRequestBuilder =
    http("[get ] Manage Your CIS Return Dashboard for UHD Contractor Control Group page")
      .get(session => cisManageFrontendUrl + "/manage-cis-return/" + UserData.forUser(session)._2)
      .check(status.is(200))

  def getManageYourCISReturnPage(cisId: String): HttpRequestBuilder =
    http("[get ] Manage Your CIS Return Dashboard for UHD Contractor Control Group page")
      .get(cisManageFrontendUrl + s"/manage-cis-return/$cisId")
      .check(status.is(200))

}
