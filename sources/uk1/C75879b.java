package uk1;

import a41.MapObj;
import a41.MapProductSelected;
import ar0.AffiliateCopyButtonSelected;
import as0.AffiliateCustomUrlCancelSelected;
import at0.AffiliateTravelerCollectionItemDescriptionSeeLessSelected;
import au0.AffiliateTravelerViewMoreShareSelected;
import ay0.CuratedTripPoiSelected;
import br0.AffiliateCreateTagSaveFailed;
import bs0.AffiliateCustomUrlIncludeDatesSelected;
import bt0.AffiliateTravelerCollectionItemDescriptionSeeMoreSelected;
import bu0.AffiliateUrlToggleSelected;
import by0.CuratedTripRestaurantSaveSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import cr0.AffiliateCreateTagSaveSucceeded;
import cs0.AffiliateCustomUrlSaveFailed;
import ct0.AffiliateTravelerCollectionItemHeartRemoveSelected;
import cu0.AffiliateVideoContentGuidelinesSelected;
import cy0.CuratedTripRestaurantSelected;
import dr0.AffiliateCreatelinkClosedSelected;
import ds0.AffiliateCustomUrlSaveSelected;
import dt0.AffiliateTravelerCollectionItemHeartSaveSelected;
import du0.AffiliateVideoUploadCancelUploadSelected;
import dy0.CuratedTripSeeLessSelected;
import er0.AffiliateCreatelinkLinkSelected;
import es0.AffiliateCustomUrlSaveSucceeded;
import et0.AffiliateTravelerCollectionItemNavSelected;
import eu0.AffiliateVideoUploadChangeVideoSelected;
import ey0.CuratedTripSeeMoreSelected;
import fr0.AffiliateCreatelinkSucceeded;
import fs0.AffiliateDownloadPhotoSelected;
import ft0.AffiliateTravelerCollectionKeepBrowsingPresented;
import fu0.AffiliateVideoUploadCloseFaqSelected;
import fy0.CuratedTripSelected;
import gs0.AffiliateDownloadPhotosNavSelected;
import gt0.AffiliateTravelerCollectionKeepBrowsingShopSelected;
import gu0.AffiliateVideoUploadCloseSelected;
import gy0.CuratedTripShareSelected;
import hs0.AffiliateDownloadTermsConditionsSelected;
import ht0.AffiliateTravelerCollectionKeepBrowsingViewMoreShopsSelected;
import hu0.AffiliateVideoUploadDoneSelected;
import hy0.CuratedTripStaySelected;
import io.ably.lib.transport.Defaults;
import iq0.AffiliateAccountCoachmarkSelected;
import is0.AffiliateGenerateUploadUrlFailed;
import iu0.AffiliateVideoUploadFormFailed;
import iy0.CuratedTripStaysNavSelected;
import j81.ProductSelected;
import java.util.Iterator;
import jq0.AffiliateAccountDashboardBackSelected;
import js0.AffiliateGenerateUploadUrlSucceeded;
import jt0.AffiliateTravelerCollectionSucceeded;
import ju0.AffiliateVideoUploadItemSelected;
import jy0.CuratedTripSucceeded;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kq0.AffiliateAccountDashboardFailed;
import ks0.AffiliateInitiateAccountLinkFailed;
import ku0.AffiliateVideoUploadKeepVideoSelected;
import ky0.CuratedTripsNavSelected;
import lq0.AffiliateAccountDashboardItemSelected;
import lr0.AffiliateCreatorCollectionFormFieldSelected;
import ls0.AffiliateInitiateAccountLinkSucceeded;
import lu0.AffiliateVideoUploadOpenFaqSelected;
import ly0.CuratedTripsPresented;
import m01.FormLinkSelected;
import m31.MapExpandOpened;
import md0.vr0;
import mq0.AffiliateAccountDashboardPresented;
import mr0.AffiliateCreatorCollectionFormSaveSelected;
import ms0.AffiliateSelectPhotosSelected;
import mt0.AffiliateTravelerShopCloseSelected;
import mu0.AffiliateVideoUploadRequirementsInfoCloseSelected;
import n31.Identifiers;
import n31.MapHidden;
import n91.PropertyFavouriteApplied;
import nq0.AffiliateAccountHomepageSelected;
import ns0.AffiliateShareButtonSelected;
import nt0.AffiliateTravelerShopCollectionCardSelected;
import nu0.AffiliateVideoUploadRequirementsInfoSelected;
import oq0.AffiliateAccountLinkClosedSelected;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import os0.AffiliateSignInCancelSelected;
import ot0.AffiliateTravelerShopCurrentPicksCardSelected;
import ou0.AffiliateVideoUploadResumeUploadSelected;
import p237fc.AffiliatesExpandoTextActionFragment;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesRemoveTripItemActionFragment;
import p237fc.AffiliatesSaveTripItemActionFragment;
import p237fc.AffiliatesViewTravelerCollectionAction;
import p317ic.AffiliatesStatsQuery;
import p378kc.AffiliateAnalyticEvent;
import p378kc.AffiliateSaveAction;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesBackAction;
import p378kc.AffiliatesCancelAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesCopyLinkAction;
import p378kc.AffiliatesCreateLinkAction;
import p378kc.AffiliatesDownloadImageAction;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesLinkAccountAction;
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesOpenNativeSettingsAction;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesPagingNextAction;
import p378kc.AffiliatesPagingPrevAction;
import p378kc.AffiliatesSelectVideoAction;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesShowCreateTagFormAction;
import p378kc.AffiliatesShowDescriptiveLinkFormAction;
import p378kc.AffiliatesShowDialogAction;
import p378kc.AffiliatesShowDownloadImagesGalleryFormAction;
import p378kc.AffiliatesShowVanityLinkFormAction;
import p378kc.AffiliatesSignInFirstAction;
import p378kc.AffiliatesStatsFailureResponse;
import p378kc.AffiliatesSubmitAction;
import p378kc.AffiliatesTextFieldSelectionAction;
import p378kc.AffiliatesVanityLinkSaveAction;
import p91.PropertyFavouriteRemoved;
import pq0.AffiliateAccountLinkedContinueSelected;
import ps0.AffiliateSignInClosedSelected;
import pt0.AffiliateTravelerShopCurrentPicksNavSelected;
import pu0.AffiliateVideoUploadSubmitItemSelected;
import qq0.AffiliateAccountLinkedGoToAccountSelected;
import qs0.AffiliateSignInSelected;
import qt0.AffiliateTravelerShopFailed;
import qu0.AffiliateVideoUploadValidationErrorPresented;
import qu0.VideoListItem;
import r31.MapOpened;
import rq0.AffiliateAccountPresented;
import rs0.AffiliateSubmitVideoFailed;
import rt0.AffiliateTravelerShopShareSelected;
import ru0.AffiliateVideoUploadVideoAccessDismissSelected;
import s31.MapPinSelected;
import s72.C68042r;
import sq0.AffiliateAccountProgramSelected;
import ss0.AffiliateSubmitVideoSucceeded;
import st0.AffiliateTravelerShopSocialPlatformSelected;
import su0.AffiliateVideoUploadVideoAccessOpenNativeSettingsSelected;
import sx0.CuratedTripCloseSelected;
import t01.Form;
import t01.FormPresented;
import tc2.C72096b;
import tq0.AffiliateAccountSelected;
import ts0.AffiliateTermsConditionsSelected;
import ts0.Event;
import ts0.Experience;
import tt0.AffiliateTravelerShopSucceeded;
import tu0.AffiliateVideoUploadViewVideosSelected;
import tx0.CuratedTripFailed;
import tz2.InterfaceC74590v;
import uq0.AffiliateAlternativePropertySelected;
import us0.AffiliateToolbarSucceeded;
import ut0.AffiliateTravelerSurveyPresented;
import uu0.AffiliateViewstatsClosedSelected;
import ux0.CuratedTripItinerarySaveSelected;
import vq0.AffiliateButtonSelected;
import vt0.AffiliateTravelerViewMoreCardSelected;
import vu0.AffiliateViewstatsFailed;
import vx0.CuratedTripMapShareSelected;
import wq0.AffiliateConfirmAccountLinkCancelSelected;
import wt0.AffiliateTravelerViewMoreCloseSelected;
import wu0.AffiliateViewstatsSucceeded;
import wx0.CuratedTripMoreTripsNavSelected;
import xq0.AffiliateConfirmAccountLinkContinueSelected;
import xs0.AffiliateTravelerCollectionCloseSelected;
import xt0.AffiliateTravelerViewMoreFailed;
import xx0.CuratedTripMoreTripsPresented;
import yq0.AffiliateConfirmAccountLinkFailed;
import ys0.AffiliateTravelerCollectionFailed;
import yt0.AffiliateTravelerViewMorePresented;
import yx0.CuratedTripMoreTripsSelected;
import z31.MapPreviewOpened;
import zq0.AffiliateConfirmAccountLinkSucceeded;
import zs0.AffiliateTravelerCollectionItemBookNowSelected;
import zx0.CuratedTripPoiSaveSelected;

/* compiled from: DynamicAffiliateEvents.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\u0007\u001a#\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0007\u001a#\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0014\u001a#\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0007\u001a#\u0010\u001a\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u0007\u001a#\u0010\u001c\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u0007\u001a#\u0010\u001f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010\u0007\u001a#\u0010 \u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b \u0010\u000b\u001a#\u0010\"\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010#\u001a#\u0010%\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020$2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b'\u0010\u000b\u001a#\u0010(\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b(\u0010\u001d\u001a#\u0010*\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020)2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b*\u0010+\u001a#\u0010,\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b,\u0010\u0007\u001a#\u0010-\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b-\u0010\u0007\u001a#\u0010.\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b.\u0010\u000b\u001a#\u0010/\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020$2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b/\u0010&\u001a#\u00100\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b0\u0010\u0007\u001a#\u00101\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b1\u0010\u0007\u001a\u001b\u00104\u001a\u00020\u0005*\u00020\u00002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105\u001a\u001b\u00106\u001a\u00020\u0005*\u00020\u00002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b6\u00105\u001a\u0019\u00109\u001a\u00020\u0005*\u00020\u00002\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:\u001a\u0019\u0010<\u001a\u00020\u0005*\u00020\u00002\u0006\u00108\u001a\u00020;¢\u0006\u0004\b<\u0010=\u001a#\u0010?\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b?\u0010@\u001a#\u0010A\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bA\u0010\u000b\u001a#\u0010B\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020)2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bB\u0010+\u001a#\u0010C\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bC\u0010@\u001a#\u0010D\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bD\u0010@\u001a#\u0010E\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bE\u0010\u0007\u001a#\u0010F\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bF\u0010\u0007\u001a#\u0010H\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020G2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bH\u0010I\u001a#\u0010K\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020J2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bK\u0010L\u001a#\u0010N\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020M2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bN\u0010O\u001a\u0019\u0010R\u001a\u00020\u0005*\u00020\u00002\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010S\u001a#\u0010T\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020M2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bT\u0010O\u001a#\u0010U\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020J2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bU\u0010L\u001a#\u0010W\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020V2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bW\u0010X\u001a#\u0010Z\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020Y2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bZ\u0010[\u001a#\u0010\\\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\\\u0010\u0007\u001a#\u0010]\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b]\u0010\u0007\u001a#\u0010^\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b^\u0010@\u001a#\u0010`\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020_2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b`\u0010a\u001a#\u0010b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020_2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bb\u0010a\u001a#\u0010c\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bc\u0010\u000b\u001a#\u0010e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020d2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\be\u0010f\u001a#\u0010g\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020d2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bg\u0010f\u001a%\u0010h\u001a\u00020\u0005*\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bh\u0010\u0007\u001a#\u0010i\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bi\u0010\u0007\u001a#\u0010j\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bj\u0010\u0007\u001a#\u0010l\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020k2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bl\u0010m\u001a#\u0010n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bn\u0010\u0014\u001a#\u0010p\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020o2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bp\u0010q\u001a#\u0010s\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bs\u0010t\u001a#\u0010v\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020u2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bv\u0010w\u001a#\u0010y\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020x2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\by\u0010z\u001a#\u0010|\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020{2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b|\u0010}\u001a#\u0010~\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b~\u0010@\u001a&\u0010\u0080\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u007f2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a(\u0010\u0084\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a'\u0010\u0087\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a'\u0010\u0089\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0082\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u0085\u0001\u001a'\u0010\u008a\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u0088\u0001\u001a'\u0010\u008b\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008b\u0001\u0010\u0088\u0001\u001a'\u0010\u008c\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0082\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u0085\u0001\u001a'\u0010\u008d\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008d\u0001\u0010\u0088\u0001\u001a'\u0010\u008e\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0082\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u0085\u0001\u001a'\u0010\u008f\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0088\u0001\u001a'\u0010\u0090\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0086\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0090\u0001\u0010\u0088\u0001\u001a\u0014\u0010\u0091\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0014\u0010\u0093\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001\u001a'\u0010\u0095\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0094\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a'\u0010\u0098\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030\u0097\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0014\u0010\u009a\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u0092\u0001\u001a\u0014\u0010\u009b\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u0092\u0001\u001a\u0014\u0010\u009c\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u0092\u0001\u001a\u0014\u0010\u009d\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\b\u009d\u0001\u0010\u0092\u0001\u001a\u001c\u0010\u009e\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u001e\u0010¢\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010¡\u0001\u001a\u00030 \u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001\u001a\u001e\u0010¦\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001\u001a\u001c\u0010¨\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0006\b¨\u0001\u0010©\u0001\u001a\u001e\u0010«\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010ª\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001a\u001e\u0010\u00ad\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010ª\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001\u001a\u001e\u0010°\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010¯\u0001\u001a\u00030®\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001\u001a\u001c\u0010²\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0006\b²\u0001\u0010©\u0001\u001a\u001c\u0010³\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0006\b³\u0001\u0010©\u0001\u001a\u001c\u0010´\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>¢\u0006\u0006\b´\u0001\u0010µ\u0001\u001a\u001c\u0010¶\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020>¢\u0006\u0006\b¶\u0001\u0010µ\u0001\u001a\u001e\u0010·\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b·\u0001\u0010§\u0001\u001a4\u0010¼\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010¹\u0001\u001a\u00030¸\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010\u00032\t\u0010»\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\b¼\u0001\u0010½\u0001\u001a\u001c\u0010¾\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0006\b¾\u0001\u0010©\u0001\u001a\u001c\u0010¿\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020{¢\u0006\u0006\b¿\u0001\u0010À\u0001\u001a\u001c\u0010Á\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0006\bÁ\u0001\u0010©\u0001\u001a\u001c\u0010Â\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020{¢\u0006\u0006\bÂ\u0001\u0010À\u0001\u001a(\u0010Ä\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u0002\u001a\u00030Ã\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bÄ\u0001\u0010Å\u0001\u001a\u001c\u0010Æ\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bÆ\u0001\u0010\u009f\u0001\u001a\u001c\u0010Ç\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bÇ\u0001\u0010\u009f\u0001\u001a'\u0010È\u0001\u001a\u00020\u0005*\u00020\u00002\u0007\u0010\u000f\u001a\u00030 \u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\bÈ\u0001\u0010É\u0001\u001a\u001c\u0010Ê\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bÊ\u0001\u0010\u009f\u0001\u001a\u001c\u0010Ë\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bË\u0001\u0010\u009f\u0001\u001a%\u0010Ì\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0005\bÌ\u0001\u0010\u001d\u001a%\u0010Í\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0005\bÍ\u0001\u0010\u001d\u001a%\u0010Î\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0005\bÎ\u0001\u0010\u000b\u001a%\u0010Ï\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020)2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0005\bÏ\u0001\u0010+\u001a%\u0010Ð\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000f\u001a\u00020d2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0005\bÐ\u0001\u0010f\u001a\u001c\u0010Ñ\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bÑ\u0001\u0010\u009f\u0001\u001a\u001c\u0010Ò\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0006\bÒ\u0001\u0010\u009f\u0001\u001a\u0014\u0010Ó\u0001\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0006\bÓ\u0001\u0010\u0092\u0001\u001a'\u0010Õ\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0007\u0010Ô\u0001\u001a\u00020\u0003¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001\u001a2\u0010Û\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010Ø\u0001\u001a\u00030×\u00012\b\u0010Ú\u0001\u001a\u00030Ù\u0001¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001\u001a3\u0010Þ\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00032\b\u0010Ú\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\bÞ\u0001\u0010ß\u0001\u001a)\u0010à\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bà\u0001\u0010Ö\u0001\u001a)\u0010á\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bá\u0001\u0010Ö\u0001\u001a)\u0010â\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bâ\u0001\u0010Ö\u0001\u001a)\u0010ã\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bã\u0001\u0010Ö\u0001\u001a)\u0010ä\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bä\u0001\u0010Ö\u0001\u001a)\u0010å\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bå\u0001\u0010Ö\u0001\u001a)\u0010æ\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bæ\u0001\u0010Ö\u0001\u001a)\u0010ç\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bç\u0001\u0010Ö\u0001\u001a)\u0010è\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bè\u0001\u0010Ö\u0001\u001a)\u0010é\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bé\u0001\u0010Ö\u0001\u001a)\u0010ê\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bê\u0001\u0010Ö\u0001\u001a)\u0010ë\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bë\u0001\u0010Ö\u0001\u001a)\u0010ì\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bì\u0001\u0010Ö\u0001\u001a)\u0010í\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bí\u0001\u0010Ö\u0001\u001a)\u0010î\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bî\u0001\u0010Ö\u0001\u001a)\u0010ï\u0001\u001a\u00020\u0005*\u00020\u00002\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0006\bï\u0001\u0010Ö\u0001\u001a)\u0010ð\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bð\u0001\u0010Ö\u0001\u001a)\u0010ñ\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bñ\u0001\u0010Ö\u0001\u001a)\u0010ò\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bò\u0001\u0010Ö\u0001\u001a)\u0010ó\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bó\u0001\u0010Ö\u0001\u001a)\u0010ô\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bô\u0001\u0010Ö\u0001\u001a)\u0010õ\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bõ\u0001\u0010Ö\u0001\u001a)\u0010ö\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bö\u0001\u0010Ö\u0001\u001a)\u0010÷\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\b÷\u0001\u0010Ö\u0001\u001a)\u0010ø\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bø\u0001\u0010Ö\u0001\u001a)\u0010ù\u0001\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bù\u0001\u0010Ö\u0001\u001a\u001c\u0010ü\u0001\u001a\u0004\u0018\u00010\u00032\b\u0010û\u0001\u001a\u00030ú\u0001¢\u0006\u0006\bü\u0001\u0010ý\u0001\u001a\u001b\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00032\u0007\u0010þ\u0001\u001a\u00020\u0003¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002¨\u0006\u0081\u0002"}, m122960d2 = {"Ltz2/v;", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "", "pageName", "", "l2", "(Ltz2/v;Lkc/ke;Ljava/lang/String;)V", "Lkc/c4;", "affiliatesCloseAction", "X0", "(Ltz2/v;Lkc/c4;Ljava/lang/String;)V", "y1", "z1", "Lkc/sh;", "action", "f1", "(Ltz2/v;Lkc/sh;Ljava/lang/String;)V", "Lkc/i3;", "e1", "(Ltz2/v;Lkc/i3;Ljava/lang/String;)V", "Lkc/ko;", "F1", "(Ltz2/v;Lkc/ko;Ljava/lang/String;)V", "k2", "g1", "h1", "Lkc/fj;", "Z0", "(Ltz2/v;Lkc/fj;Ljava/lang/String;)V", "G1", "l1", "j1", "Lkc/s7;", "i1", "(Ltz2/v;Lkc/s7;Ljava/lang/String;)V", "Lkc/e9;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ltz2/v;Lkc/e9;Ljava/lang/String;)V", "E1", "Y0", "Lkc/mm;", "D1", "(Ltz2/v;Lkc/mm;Ljava/lang/String;)V", "n1", "m1", "h2", "k1", "j2", "i2", "Lic/i$a;", "affiliatesStats", "F", "(Ltz2/v;Lic/i$a;)V", "P0", "Lkc/gi;", ReqResponseLog.KEY_RESPONSE, "Q0", "(Ltz2/v;Lkc/gi;)V", "Lkc/sp;", "L0", "(Ltz2/v;Lkc/sp;)V", "Lkc/lk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lkc/lk;Ljava/lang/String;)V", "U1", "a2", "b2", "W1", "c2", "Z1", "Lfc/p5;", "V1", "(Ltz2/v;Lfc/p5;Ljava/lang/String;)V", "Lkc/bl;", "Y1", "(Ltz2/v;Lkc/bl;Ljava/lang/String;)V", "Lkc/yk;", "X1", "(Ltz2/v;Lkc/yk;Ljava/lang/String;)V", "Ltc2/b;", "impressionAnalytics", "N0", "(Ltz2/v;Ltc2/b;)V", "O1", "P1", "Lfc/m1;", "N1", "(Ltz2/v;Lfc/m1;Ljava/lang/String;)V", "Lfc/j1;", "M1", "(Ltz2/v;Lfc/j1;Ljava/lang/String;)V", "T1", "I1", "J1", "Lfc/d0;", "K1", "(Ltz2/v;Lfc/d0;Ljava/lang/String;)V", "L1", "H1", "Lfc/d1;", "S1", "(Ltz2/v;Lfc/d1;Ljava/lang/String;)V", "R1", "Q1", "s1", "u1", "Lkc/tu;", "t1", "(Ltz2/v;Lkc/tu;Ljava/lang/String;)V", "q1", "Lkc/ho;", "g2", "(Ltz2/v;Lkc/ho;Ljava/lang/String;)V", "Lkc/qn;", "e2", "(Ltz2/v;Lkc/qn;Ljava/lang/String;)V", "Lkc/nn;", "f2", "(Ltz2/v;Lkc/nn;Ljava/lang/String;)V", "Lkc/ya;", "v1", "(Ltz2/v;Lkc/ya;Ljava/lang/String;)V", "Lkc/w2;", "w1", "(Ltz2/v;Lkc/w2;Ljava/lang/String;)V", "x1", "Lkc/wn;", "C1", "(Ltz2/v;Lkc/wn;Ljava/lang/String;)V", "Lkc/o2;", "affiliatesAnalyticEvent", "r1", "(Ltz2/v;Lkc/o2;Ljava/lang/String;)V", "Lkc/qh;", "c1", "(Ltz2/v;Lkc/qh;Ljava/lang/String;)V", "a1", "R0", "S0", "T0", "b1", "V0", "U0", "W0", "r2", "(Ltz2/v;)V", "o2", "Lkc/rs;", "o1", "(Ltz2/v;Lkc/rs;Ljava/lang/String;)V", "Lkc/g0;", "A1", "(Ltz2/v;Lkc/g0;Ljava/lang/String;)V", "q2", "p2", "n2", "m2", "s", "(Ltz2/v;Lkc/ke;)V", "Lkc/gm;", "affiliatesSelectVideoAction", "t", "(Ltz2/v;Lkc/gm;)V", "Lkc/tn;", "affiliatesShowDialogAction", "x", "(Ltz2/v;Lkc/tn;)V", "w", "(Ltz2/v;Lkc/c4;)V", "affiliatesInteractionAnalyticEvent", Defaults.ABLY_VERSION_PARAM, "(Ltz2/v;Lkc/qh;)V", "o", "Lkc/ck;", "affiliatesOpenNativeSettingsAction", "D", "(Ltz2/v;Lkc/ck;)V", "C", "p", "r", "(Ltz2/v;Lkc/lk;)V", "A", "q", "Lkc/xq;", "affiliatesSubmitAction", "videoType", "dimensionsAsString", "z", "(Ltz2/v;Lkc/xq;Ljava/lang/String;Ljava/lang/String;)V", "u", "n", "(Ltz2/v;Lkc/w2;)V", "y", "m", "Lkc/d;", "B", "(Ltz2/v;Lkc/d;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "(Ltz2/v;Lkc/gm;Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "e", "d", "E", "i", "l", "h", "k", "j", "g", "payload", "W", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "La41/d;", "mapObj", "La41/c;", "identifiers", "a0", "(Ltz2/v;Ljava/lang/String;La41/d;La41/c;)V", "Ln31/d;", "S", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ln31/d;)V", "U", "C0", "K", "G0", "y0", "w0", "q0", "o0", "Y", "Q", "u0", "s0", "k0", "i0", "A0", "I0", "M", "e0", "O", "K0", "c0", "G", "g0", "I", "E0", "m0", "Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "M0", "(Lorg/json/JSONObject;)Ljava/lang/String;", "jsonString", "O0", "(Ljava/lang/String;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uk1.b */
/* loaded from: classes18.dex */
public final class C75879b {
    /* renamed from: A */
    public static final void m237698A(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Event eventM233629a = Event.INSTANCE.m233630a().m233629a();
        Experience experienceM233631a = Experience.INSTANCE.m233632a("Affiliate Video Upload").m233631a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateTermsConditionsSelected.INSTANCE.m233628a(eventM233629a, experienceM233631a).m233627a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: A0 */
    public static final void m237699A0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripSelected.INSTANCE.m84969a(fy0.Event.INSTANCE.m84971a().m84970a(), fy0.Experience.INSTANCE.m84973a(pageName).m84972a()).m84968a(), str);
    }

    /* renamed from: A1 */
    public static final void m237700A1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliateSaveAction action, @NotNull String pageName) {
        AffiliatesAnalyticEvent affiliatesAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateCreatorCollectionFormSaveSelected affiliateCreatorCollectionFormSaveSelectedM166687a = AffiliateCreatorCollectionFormSaveSelected.INSTANCE.m166688a(mr0.Event.INSTANCE.m166690a().m166689a(), mr0.Experience.INSTANCE.m166692a(pageName).m166691a()).m166687a();
        AffiliateSaveAction.Analytic analytic = (AffiliateSaveAction.Analytic) CollectionsKt.firstOrNull(action.m117628a());
        interfaceC74590v.track(affiliateCreatorCollectionFormSaveSelectedM166687a, (analytic == null || (affiliatesAnalyticEvent = analytic.getAffiliatesAnalyticEvent()) == null) ? null : affiliatesAnalyticEvent.getPayload());
    }

    /* renamed from: B */
    public static final void m237701B(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliateAnalyticEvent affiliatesImpressionAnalyticEvent, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        qu0.Event eventM196368a = qu0.Event.INSTANCE.m196369a().m196368a();
        qu0.Experience experienceM196370a = qu0.Experience.INSTANCE.m196371a("Affiliate Video Upload").m196370a();
        VideoListItem[] videoListItemArr = {VideoListItem.INSTANCE.m196374a().m196373b(str).m196372a()};
        AffiliateVideoUploadValidationErrorPresented affiliateVideoUploadValidationErrorPresentedM196366a = AffiliateVideoUploadValidationErrorPresented.INSTANCE.m196367a(eventM196368a, experienceM196370a).m196366a();
        affiliateVideoUploadValidationErrorPresentedM196366a.m196365a(videoListItemArr);
        interfaceC74590v.track(affiliateVideoUploadValidationErrorPresentedM196366a, affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: B0 */
    public static /* synthetic */ void m237702B0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237699A0(interfaceC74590v, str, str2);
    }

    /* renamed from: B1 */
    public static /* synthetic */ void m237703B1(InterfaceC74590v interfaceC74590v, AffiliateSaveAction affiliateSaveAction, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "";
        }
        m237700A1(interfaceC74590v, affiliateSaveAction, str);
    }

    /* renamed from: C */
    public static final void m237704C(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        AffiliateVideoUploadVideoAccessDismissSelected affiliateVideoUploadVideoAccessDismissSelectedM207104a = AffiliateVideoUploadVideoAccessDismissSelected.INSTANCE.m207105a(ru0.Event.INSTANCE.m207107a().m207106a(), ru0.Experience.INSTANCE.m207109a("Affiliate Video Upload").m207108a()).m207104a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(affiliateVideoUploadVideoAccessDismissSelectedM207104a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: C0 */
    public static final void m237705C0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripShareSelected.INSTANCE.m92510a(gy0.Event.INSTANCE.m92512a().m92511a(), gy0.Experience.INSTANCE.m92514a(pageName).m92513a()).m92509a(), str);
    }

    /* renamed from: C1 */
    public static final void m237706C1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowDownloadImagesGalleryFormAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ms0.Event eventM166736a = ms0.Event.INSTANCE.m166737a().m166736a();
        ms0.Experience experienceM166738a = ms0.Experience.INSTANCE.m166739a(pageName).m166738a();
        AffiliatesShowDownloadImagesGalleryFormAction.Analytic analytic = (AffiliatesShowDownloadImagesGalleryFormAction.Analytic) CollectionsKt.firstOrNull(action.m119864a());
        interfaceC74590v.track(AffiliateSelectPhotosSelected.INSTANCE.m166735a(eventM166736a, experienceM166738a).m166734a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: D */
    public static final void m237707D(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOpenNativeSettingsAction affiliatesOpenNativeSettingsAction) {
        AffiliateAnalyticEvent affiliateAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesOpenNativeSettingsAction, "affiliatesOpenNativeSettingsAction");
        AffiliateVideoUploadVideoAccessOpenNativeSettingsSelected affiliateVideoUploadVideoAccessOpenNativeSettingsSelectedM217701a = AffiliateVideoUploadVideoAccessOpenNativeSettingsSelected.INSTANCE.m217702a(su0.Event.INSTANCE.m217704a().m217703a(), su0.Experience.INSTANCE.m217706a("Affiliate Video Upload").m217705a()).m217701a();
        AffiliatesOpenNativeSettingsAction.Analytic analytic = (AffiliatesOpenNativeSettingsAction.Analytic) CollectionsKt.firstOrNull(affiliatesOpenNativeSettingsAction.m117231a());
        interfaceC74590v.track(affiliateVideoUploadVideoAccessOpenNativeSettingsSelectedM217701a, (analytic == null || (affiliateAnalyticEvent = analytic.getAffiliateAnalyticEvent()) == null) ? null : affiliateAnalyticEvent.getPayload());
    }

    /* renamed from: D0 */
    public static /* synthetic */ void m237708D0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237705C0(interfaceC74590v, str, str2);
    }

    /* renamed from: D1 */
    public static final void m237709D1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShareLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ns0.Event eventM174701a = ns0.Event.INSTANCE.m174702a().m174701a();
        ns0.Experience experienceM174703a = ns0.Experience.INSTANCE.m174704a(pageName).m174703a();
        AffiliatesShareLinkAction.Analytic analytic = (AffiliatesShareLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118497a());
        interfaceC74590v.track(AffiliateShareButtonSelected.INSTANCE.m174700a(eventM174701a, experienceM174703a).m174699a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: E */
    public static final void m237710E(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesNavigateAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateVideoUploadViewVideosSelected affiliateVideoUploadViewVideosSelectedM233764a = AffiliateVideoUploadViewVideosSelected.INSTANCE.m233765a(tu0.Event.INSTANCE.m233767a().m233766a(), tu0.Experience.INSTANCE.m233769a(pageName).m233768a()).m233764a();
        AffiliatesNavigateAction.Analytic analytic = (AffiliatesNavigateAction.Analytic) CollectionsKt.firstOrNull(action.m117574a());
        interfaceC74590v.track(affiliateVideoUploadViewVideosSelectedM233764a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: E0 */
    public static final void m237711E0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripStaysNavSelected.INSTANCE.m106944a(iy0.Event.INSTANCE.m106946a().m106945a(), iy0.Experience.INSTANCE.m106948a(pageName).m106947a()).m106943a(), str);
    }

    /* renamed from: E1 */
    public static final void m237712E1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ps0.Event eventM190282a = ps0.Event.INSTANCE.m190283a().m190282a();
        ps0.Experience experienceM190284a = ps0.Experience.INSTANCE.m190285a(pageName).m190284a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(AffiliateSignInClosedSelected.INSTANCE.m190281a(eventM190282a, experienceM190284a).m190280a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: F */
    public static final void m237713F(@NotNull InterfaceC74590v interfaceC74590v, AffiliatesStatsQuery.AffiliatesStats affiliatesStats) {
        AffiliatesStatsFailureResponse affiliatesStatsFailureResponse;
        AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (affiliatesStats != null && (affiliatesLodgingStatsSuccessResponse = affiliatesStats.getAffiliatesLodgingStatsSuccessResponse()) != null) {
            m237807h2(interfaceC74590v, affiliatesLodgingStatsSuccessResponse.getCloseAction().getAffiliatesCloseAction(), "View Stats Panel");
        }
        if (affiliatesStats == null || (affiliatesStatsFailureResponse = affiliatesStats.getAffiliatesStatsFailureResponse()) == null) {
            return;
        }
        m237807h2(interfaceC74590v, affiliatesStatsFailureResponse.getCloseAction().getAffiliatesCloseAction(), "View Stats Panel");
    }

    /* renamed from: F0 */
    public static /* synthetic */ void m237714F0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237711E0(interfaceC74590v, str, str2);
    }

    /* renamed from: F1 */
    public static final void m237715F1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesSignInFirstAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateSignInSelected affiliateSignInSelectedM196031a = AffiliateSignInSelected.INSTANCE.m196032a(qs0.Event.INSTANCE.m196034a().m196033a(), qs0.Experience.INSTANCE.m196036a(pageName).m196035a()).m196031a();
        AffiliatesSignInFirstAction.Analytic analytic = (AffiliatesSignInFirstAction.Analytic) CollectionsKt.firstOrNull(action.m118267a());
        interfaceC74590v.track(affiliateSignInSelectedM196031a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: G */
    public static final void m237716G(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripMoreTripsNavSelected.INSTANCE.m256280a(wx0.Event.INSTANCE.m256282a().m256281a(), wx0.Experience.INSTANCE.m256284a(pageName).m256283a()).m256279a(), str);
    }

    /* renamed from: G0 */
    public static final void m237717G0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripStaySelected.INSTANCE.m98604a(hy0.Event.INSTANCE.m98606a().m98605a(), hy0.Experience.INSTANCE.m98608a(pageName).m98607a()).m98603a(), str);
    }

    /* renamed from: G1 */
    public static final void m237718G1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateToolbarSucceeded.INSTANCE.m239438a(us0.Event.INSTANCE.m239440a().m239439a(), us0.Experience.INSTANCE.m239442a(pageName).m239441a()).m239437a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: H */
    public static /* synthetic */ void m237719H(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237716G(interfaceC74590v, str, str2);
    }

    /* renamed from: H0 */
    public static /* synthetic */ void m237720H0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237717G0(interfaceC74590v, str, str2);
    }

    /* renamed from: H1 */
    public static final void m237721H1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2;
        String payload;
        String strM237741O0;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        if (analytic != null && (affiliatesInteractionAnalyticEvent2 = analytic.getAffiliatesInteractionAnalyticEvent()) != null && (payload = affiliatesInteractionAnalyticEvent2.getPayload()) != null && (strM237741O0 = m237741O0(payload)) != null) {
            pageName = strM237741O0;
        }
        xs0.Event eventM264107a = xs0.Event.INSTANCE.m264108a().m264107a();
        xs0.Experience experienceM264109a = xs0.Experience.INSTANCE.m264110a(pageName).m264109a();
        AffiliatesCloseAction.Analytic analytic2 = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        interfaceC74590v.track(AffiliateTravelerCollectionCloseSelected.INSTANCE.m264106a(eventM264107a, experienceM264109a).m264105a(), (analytic2 == null || (affiliatesInteractionAnalyticEvent = analytic2.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: I */
    public static final void m237722I(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripMoreTripsSelected.INSTANCE.m270965a(yx0.Event.INSTANCE.m270967a().m270966a(), yx0.Experience.INSTANCE.m270969a(pageName).m270968a()).m270964a(), str);
    }

    /* renamed from: I0 */
    public static final void m237723I0(@NotNull InterfaceC74590v interfaceC74590v, String str, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripSucceeded.INSTANCE.m114974a(jy0.Event.INSTANCE.m114976a().m114975a(), jy0.Experience.INSTANCE.m114978a(pageName).m114977a()).m114973a(), str);
    }

    /* renamed from: I1 */
    public static final void m237724I1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateTravelerCollectionFailed.INSTANCE.m270131a(ys0.Event.INSTANCE.m270133a().m270132a(), ys0.Experience.INSTANCE.m270135a(pageName).m270134a()).m270130a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: J */
    public static /* synthetic */ void m237725J(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237722I(interfaceC74590v, str, str2);
    }

    /* renamed from: J0 */
    public static /* synthetic */ void m237726J0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "Curated Trip";
        }
        m237723I0(interfaceC74590v, str, str2);
    }

    /* renamed from: J1 */
    public static final void m237727J1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        zs0.Event eventM278372a = zs0.Event.INSTANCE.m278373a().m278372a();
        zs0.Experience experienceM278374a = zs0.Experience.INSTANCE.m278375a(pageName).m278374a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemBookNowSelected.INSTANCE.m278371a(eventM278372a, experienceM278374a).m278370a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: K */
    public static final void m237728K(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripCloseSelected.INSTANCE.m218929a(sx0.Event.INSTANCE.m218931a().m218930a(), sx0.Experience.INSTANCE.m218933a(pageName).m218932a()).m218928a(), str);
    }

    /* renamed from: K0 */
    public static final void m237729K0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripsPresented.INSTANCE.m143604a(ly0.Event.INSTANCE.m143606a().m143605a(), ly0.Experience.INSTANCE.m143608a(pageName).m143607a()).m143603a(), str);
    }

    /* renamed from: K1 */
    public static final void m237730K1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesExpandoTextActionFragment action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        at0.Event eventM25078a = at0.Event.INSTANCE.m25079a().m25078a();
        at0.Experience experienceM25080a = at0.Experience.INSTANCE.m25081a(pageName).m25080a();
        AffiliatesExpandoTextActionFragment.Analytic analytic = (AffiliatesExpandoTextActionFragment.Analytic) CollectionsKt.firstOrNull(action.m79411a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemDescriptionSeeLessSelected.INSTANCE.m25077a(eventM25078a, experienceM25080a).m25076a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: L */
    public static /* synthetic */ void m237731L(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237728K(interfaceC74590v, str, str2);
    }

    /* renamed from: L0 */
    public static final void m237732L0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesStatsFailureResponse response) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = response.m119318d().iterator();
        while (it.hasNext()) {
            m237811i2(interfaceC74590v, ((AffiliatesStatsFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "View Stats Panel");
        }
    }

    /* renamed from: L1 */
    public static final void m237733L1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesExpandoTextActionFragment action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        bt0.Event eventM29841a = bt0.Event.INSTANCE.m29842a().m29841a();
        bt0.Experience experienceM29843a = bt0.Experience.INSTANCE.m29844a(pageName).m29843a();
        AffiliatesExpandoTextActionFragment.Analytic analytic = (AffiliatesExpandoTextActionFragment.Analytic) CollectionsKt.firstOrNull(action.m79411a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemDescriptionSeeMoreSelected.INSTANCE.m29840a(eventM29841a, experienceM29843a).m29839a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: M */
    public static final void m237734M(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripFailed.INSTANCE.m234362a(tx0.Event.INSTANCE.m234364a().m234363a(), tx0.Experience.INSTANCE.m234366a(pageName).m234365a()).m234361a(), str);
    }

    /* renamed from: M0 */
    public static final String m237735M0(@NotNull JSONObject json) throws JSONException {
        String strM237735M0;
        Intrinsics.checkNotNullParameter(json, "json");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = json.get(next);
            if (Intrinsics.m123810e(next, "page_name")) {
                return obj.toString();
            }
            if ((obj instanceof JSONObject) && (strM237735M0 = m237735M0((JSONObject) obj)) != null) {
                return strM237735M0;
            }
        }
        return null;
    }

    /* renamed from: M1 */
    public static final void m237736M1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesRemoveTripItemActionFragment action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ct0.Event eventM60485a = ct0.Event.INSTANCE.m60486a().m60485a();
        ct0.Experience experienceM60487a = ct0.Experience.INSTANCE.m60488a(pageName).m60487a();
        AffiliatesRemoveTripItemActionFragment.Analytic analytic = (AffiliatesRemoveTripItemActionFragment.Analytic) CollectionsKt.firstOrNull(action.m79554a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemHeartRemoveSelected.INSTANCE.m60484a(eventM60485a, experienceM60487a).m60483a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: N */
    public static /* synthetic */ void m237737N(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237734M(interfaceC74590v, str, str2);
    }

    /* renamed from: N0 */
    public static final void m237738N0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull C72096b impressionAnalytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        String str = impressionAnalytics.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String();
        if (str == null) {
            str = "";
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, impressionAnalytics.getEventName(), vr0.INSTANCE.m161354b("Curated Trip Dynamic Map")));
    }

    /* renamed from: N1 */
    public static final void m237739N1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesSaveTripItemActionFragment action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        dt0.Event eventM67699a = dt0.Event.INSTANCE.m67700a().m67699a();
        dt0.Experience experienceM67701a = dt0.Experience.INSTANCE.m67702a(pageName).m67701a();
        AffiliatesSaveTripItemActionFragment.Analytic analytic = (AffiliatesSaveTripItemActionFragment.Analytic) CollectionsKt.firstOrNull(action.m79679a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemHeartSaveSelected.INSTANCE.m67698a(eventM67699a, experienceM67701a).m67697a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: O */
    public static final void m237740O(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripItinerarySaveSelected.INSTANCE.m240519a(ux0.Event.INSTANCE.m240521a().m240520a(), ux0.Experience.INSTANCE.m240523a(pageName).m240522a()).m240518a(), str);
    }

    /* renamed from: O0 */
    public static final String m237741O0(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return m237735M0(new JSONObject(jsonString));
    }

    /* renamed from: O1 */
    public static final void m237742O1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesPagingNextAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        et0.Event eventM76172a = et0.Event.INSTANCE.m76173a().m76172a();
        et0.Experience experienceM76174a = et0.Experience.INSTANCE.m76175a(pageName).m76174a();
        AffiliatesPagingNextAction.Analytic analytic = (AffiliatesPagingNextAction.Analytic) CollectionsKt.firstOrNull(action.m120173a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemNavSelected.INSTANCE.m76171a(eventM76172a, experienceM76174a).m76170a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: P */
    public static /* synthetic */ void m237743P(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237740O(interfaceC74590v, str, str2);
    }

    /* renamed from: P0 */
    public static final void m237744P0(@NotNull InterfaceC74590v interfaceC74590v, AffiliatesStatsQuery.AffiliatesStats affiliatesStats) {
        AffiliatesStatsFailureResponse affiliatesStatsFailureResponse;
        AffiliatesCreateLinkAction affiliatesCreateLinkAction;
        AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse;
        AffiliatesCreateLinkAction affiliatesCreateLinkAction2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (affiliatesStats != null && (affiliatesLodgingStatsSuccessResponse = affiliatesStats.getAffiliatesLodgingStatsSuccessResponse()) != null && (affiliatesCreateLinkAction2 = affiliatesLodgingStatsSuccessResponse.getGetLink().getAffiliatesStandardLink().getAction().getAffiliatesCreateLinkAction()) != null) {
            m237818k1(interfaceC74590v, affiliatesCreateLinkAction2, "View Stats Panel");
        }
        if (affiliatesStats == null || (affiliatesStatsFailureResponse = affiliatesStats.getAffiliatesStatsFailureResponse()) == null || (affiliatesCreateLinkAction = affiliatesStatsFailureResponse.getGetLink().getAffiliatesStandardLink().getAction().getAffiliatesCreateLinkAction()) == null) {
            return;
        }
        m237818k1(interfaceC74590v, affiliatesCreateLinkAction, "View Stats Panel");
    }

    /* renamed from: P1 */
    public static final void m237745P1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesPagingPrevAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        et0.Event eventM76172a = et0.Event.INSTANCE.m76173a().m76172a();
        et0.Experience experienceM76174a = et0.Experience.INSTANCE.m76175a(pageName).m76174a();
        AffiliatesPagingPrevAction.Analytic analytic = (AffiliatesPagingPrevAction.Analytic) CollectionsKt.firstOrNull(action.m117101a());
        interfaceC74590v.track(AffiliateTravelerCollectionItemNavSelected.INSTANCE.m76171a(eventM76172a, experienceM76174a).m76170a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: Q */
    public static final void m237746Q(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(MapExpandOpened.INSTANCE.m145501a(m31.Event.INSTANCE.m145497a().m145496a(), m31.Experience.INSTANCE.m145499a(pageName).m145498a()).m145500a(), str);
    }

    /* renamed from: Q0 */
    public static final void m237747Q0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesLodgingStatsSuccessResponse response) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = response.m117716e().iterator();
        while (it.hasNext()) {
            m237815j2(interfaceC74590v, ((AffiliatesLodgingStatsSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "View Stats Panel");
        }
    }

    /* renamed from: Q1 */
    public static final void m237748Q1(@NotNull InterfaceC74590v interfaceC74590v, AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        String payload;
        String strM237741O0;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (affiliatesImpressionAnalyticEvent != null && (payload = affiliatesImpressionAnalyticEvent.getPayload()) != null && (strM237741O0 = m237741O0(payload)) != null) {
            pageName = strM237741O0;
        }
        interfaceC74590v.track(AffiliateTravelerCollectionKeepBrowsingPresented.INSTANCE.m83411a(ft0.Event.INSTANCE.m83413a().m83412a(), ft0.Experience.INSTANCE.m83415a(pageName).m83414a()).m83410a(), affiliatesImpressionAnalyticEvent != null ? affiliatesImpressionAnalyticEvent.getPayload() : null);
    }

    /* renamed from: R */
    public static /* synthetic */ void m237749R(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237746Q(interfaceC74590v, str, str2);
    }

    /* renamed from: R0 */
    public static final void m237750R0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountCoachmarkSelected.INSTANCE.m105592a(iq0.Event.INSTANCE.m105594a().m105593a(), iq0.Experience.INSTANCE.m105596a(pageName).m105595a()).m105591a(), action.getPayload());
    }

    /* renamed from: R1 */
    public static final void m237751R1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2;
        String payload;
        String strM237741O0;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliatesInwardLinkAction.Analytic analytic = (AffiliatesInwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m79414a());
        if (analytic != null && (affiliatesInteractionAnalyticEvent2 = analytic.getAffiliatesInteractionAnalyticEvent()) != null && (payload = affiliatesInteractionAnalyticEvent2.getPayload()) != null && (strM237741O0 = m237741O0(payload)) != null) {
            pageName = strM237741O0;
        }
        gt0.Event eventM91477a = gt0.Event.INSTANCE.m91478a().m91477a();
        gt0.Experience experienceM91479a = gt0.Experience.INSTANCE.m91480a(pageName).m91479a();
        AffiliatesInwardLinkAction.Analytic analytic2 = (AffiliatesInwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m79414a());
        interfaceC74590v.track(AffiliateTravelerCollectionKeepBrowsingShopSelected.INSTANCE.m91476a(eventM91477a, experienceM91479a).m91475a(), (analytic2 == null || (affiliatesInteractionAnalyticEvent = analytic2.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: S */
    public static final void m237752S(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str, @NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        interfaceC74590v.track(MapHidden.INSTANCE.m168270a(n31.Event.INSTANCE.m168264a().m168263a(), identifiers, n31.Experience.INSTANCE.m168266a(pageName).m168265a()).m168269a(), str);
    }

    /* renamed from: S0 */
    public static final void m237753S0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountDashboardBackSelected.INSTANCE.m113187a(jq0.Event.INSTANCE.m113189a().m113188a(), jq0.Experience.INSTANCE.m113191a(pageName).m113190a()).m113186a(), action.getPayload());
    }

    /* renamed from: S1 */
    public static final void m237754S1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2;
        String payload;
        String strM237741O0;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliatesInwardLinkAction.Analytic analytic = (AffiliatesInwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m79414a());
        if (analytic != null && (affiliatesInteractionAnalyticEvent2 = analytic.getAffiliatesInteractionAnalyticEvent()) != null && (payload = affiliatesInteractionAnalyticEvent2.getPayload()) != null && (strM237741O0 = m237741O0(payload)) != null) {
            pageName = strM237741O0;
        }
        ht0.Event eventM97816a = ht0.Event.INSTANCE.m97817a().m97816a();
        ht0.Experience experienceM97818a = ht0.Experience.INSTANCE.m97819a(pageName).m97818a();
        AffiliatesInwardLinkAction.Analytic analytic2 = (AffiliatesInwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m79414a());
        interfaceC74590v.track(AffiliateTravelerCollectionKeepBrowsingViewMoreShopsSelected.INSTANCE.m97815a(eventM97816a, experienceM97818a).m97814a(), (analytic2 == null || (affiliatesInteractionAnalyticEvent = analytic2.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: T */
    public static /* synthetic */ void m237755T(InterfaceC74590v interfaceC74590v, String str, String str2, Identifiers identifiers, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip Dynamic Map";
        }
        m237752S(interfaceC74590v, str, str2, identifiers);
    }

    /* renamed from: T0 */
    public static final void m237756T0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountDashboardFailed.INSTANCE.m130918a(kq0.Event.INSTANCE.m130920a().m130919a(), kq0.Experience.INSTANCE.m130922a(pageName).m130921a()).m130917a(), action.getPayload());
    }

    /* renamed from: T1 */
    public static final void m237757T1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateTravelerCollectionSucceeded.INSTANCE.m113977a(jt0.Event.INSTANCE.m113979a().m113978a(), jt0.Experience.INSTANCE.m113981a(pageName).m113980a()).m113976a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: U */
    public static final void m237758U(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(MapOpened.INSTANCE.m198073a(r31.Event.INSTANCE.m198069a().m198068a(), r31.Experience.INSTANCE.m198071a(pageName).m198070a()).m198072a(), str);
    }

    /* renamed from: U0 */
    public static final void m237759U0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountDashboardItemSelected.INSTANCE.m142143a(lq0.Event.INSTANCE.m142145a().m142144a(), lq0.Experience.INSTANCE.m142147a(pageName).m142146a()).m142142a(), action.getPayload());
    }

    /* renamed from: U1 */
    public static final void m237760U1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        mt0.Event eventM166797a = mt0.Event.INSTANCE.m166798a().m166797a();
        mt0.Experience experienceM166799a = mt0.Experience.INSTANCE.m166800a(pageName).m166799a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        interfaceC74590v.track(AffiliateTravelerShopCloseSelected.INSTANCE.m166796a(eventM166797a, experienceM166799a).m166795a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: V */
    public static /* synthetic */ void m237761V(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip Dynamic Map";
        }
        m237758U(interfaceC74590v, str, str2);
    }

    /* renamed from: V0 */
    public static final void m237762V0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountDashboardPresented.INSTANCE.m166499a(mq0.Event.INSTANCE.m166501a().m166500a(), mq0.Experience.INSTANCE.m166503a(pageName).m166502a()).m166498a(), action.getPayload());
    }

    /* renamed from: V1 */
    public static final void m237763V1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesViewTravelerCollectionAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        nt0.Event eventM174811a = nt0.Event.INSTANCE.m174812a().m174811a();
        nt0.Experience experienceM174813a = nt0.Experience.INSTANCE.m174814a(pageName).m174813a();
        AffiliatesViewTravelerCollectionAction.Analytic analytic = (AffiliatesViewTravelerCollectionAction.Analytic) CollectionsKt.firstOrNull(action.m79750a());
        interfaceC74590v.track(AffiliateTravelerShopCollectionCardSelected.INSTANCE.m174810a(eventM174811a, experienceM174813a).m174809a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: W */
    public static final void m237764W(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, @NotNull String payload) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        interfaceC74590v.track(MapPinSelected.INSTANCE.m213128a(s31.Event.INSTANCE.m213124a().m213123a(), s31.Experience.INSTANCE.m213126a(pageName).m213125a()).m213127a(), payload);
    }

    /* renamed from: W0 */
    public static final void m237765W0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountHomepageSelected.INSTANCE.m174297a(nq0.Event.INSTANCE.m174299a().m174298a(), nq0.Experience.INSTANCE.m174301a(pageName).m174300a()).m174296a(), action.getPayload());
    }

    /* renamed from: W1 */
    public static final void m237766W1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ot0.Event eventM182566a = ot0.Event.INSTANCE.m182567a().m182566a();
        ot0.Experience experienceM182568a = ot0.Experience.INSTANCE.m182569a(pageName).m182568a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateTravelerShopCurrentPicksCardSelected.INSTANCE.m182565a(eventM182566a, experienceM182568a).m182564a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: X */
    public static /* synthetic */ void m237767X(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip Dynamic Map";
        }
        m237764W(interfaceC74590v, str, str2);
    }

    /* renamed from: X0 */
    public static final void m237768X0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateAccountLinkClosedSelected affiliateAccountLinkClosedSelectedM182105a = AffiliateAccountLinkClosedSelected.INSTANCE.m182106a(oq0.Event.INSTANCE.m182108a().m182107a(), oq0.Experience.INSTANCE.m182110a(pageName).m182109a()).m182105a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(affiliateAccountLinkClosedSelectedM182105a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: X1 */
    public static final void m237769X1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesPagingNextAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        pt0.Event eventM190388a = pt0.Event.INSTANCE.m190389a().m190388a();
        pt0.Experience experienceM190390a = pt0.Experience.INSTANCE.m190391a(pageName).m190390a();
        AffiliatesPagingNextAction.Analytic analytic = (AffiliatesPagingNextAction.Analytic) CollectionsKt.firstOrNull(action.m120173a());
        interfaceC74590v.track(AffiliateTravelerShopCurrentPicksNavSelected.INSTANCE.m190387a(eventM190388a, experienceM190390a).m190386a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: Y */
    public static final void m237770Y(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(MapPreviewOpened.INSTANCE.m272203a(z31.Event.INSTANCE.m272199a().m272198a(), z31.Experience.INSTANCE.m272201a(pageName).m272200a()).m272202a(), str);
    }

    /* renamed from: Y0 */
    public static final void m237771Y0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesNavigateAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        pq0.Event eventM190213a = pq0.Event.INSTANCE.m190214a().m190213a();
        pq0.Experience experienceM190215a = pq0.Experience.INSTANCE.m190216a(pageName).m190215a();
        AffiliatesNavigateAction.Analytic analytic = (AffiliatesNavigateAction.Analytic) CollectionsKt.firstOrNull(action.m117574a());
        interfaceC74590v.track(AffiliateAccountLinkedContinueSelected.INSTANCE.m190212a(eventM190213a, experienceM190215a).m190211a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: Y1 */
    public static final void m237772Y1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesPagingPrevAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        pt0.Event eventM190388a = pt0.Event.INSTANCE.m190389a().m190388a();
        pt0.Experience experienceM190390a = pt0.Experience.INSTANCE.m190391a(pageName).m190390a();
        AffiliatesPagingPrevAction.Analytic analytic = (AffiliatesPagingPrevAction.Analytic) CollectionsKt.firstOrNull(action.m117101a());
        interfaceC74590v.track(AffiliateTravelerShopCurrentPicksNavSelected.INSTANCE.m190387a(eventM190388a, experienceM190390a).m190386a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: Z */
    public static /* synthetic */ void m237773Z(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237770Y(interfaceC74590v, str, str2);
    }

    /* renamed from: Z0 */
    public static final void m237774Z0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesNavigateAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateAccountLinkedGoToAccountSelected affiliateAccountLinkedGoToAccountSelectedM195833a = AffiliateAccountLinkedGoToAccountSelected.INSTANCE.m195834a(qq0.Event.INSTANCE.m195836a().m195835a(), qq0.Experience.INSTANCE.m195838a(pageName).m195837a()).m195833a();
        AffiliatesNavigateAction.Analytic analytic = (AffiliatesNavigateAction.Analytic) CollectionsKt.firstOrNull(action.m117574a());
        interfaceC74590v.track(affiliateAccountLinkedGoToAccountSelectedM195833a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: Z1 */
    public static final void m237775Z1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateTravelerShopFailed.INSTANCE.m196298a(qt0.Event.INSTANCE.m196300a().m196299a(), qt0.Experience.INSTANCE.m196302a(pageName).m196301a()).m196297a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: a */
    public static final void m237776a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        uq0.Event eventM238730a = uq0.Event.INSTANCE.m238731a().m238730a();
        uq0.Experience experienceM238732a = uq0.Experience.INSTANCE.m238733a(pageName).m238732a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateAlternativePropertySelected.INSTANCE.m238729a(eventM238730a, experienceM238732a).m238728a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: a0 */
    public static final void m237777a0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, @NotNull MapObj mapObj, @NotNull a41.Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(mapObj, "mapObj");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        InterfaceC74590v.a.m234668b(interfaceC74590v, MapProductSelected.INSTANCE.m677a(a41.Event.INSTANCE.m671a().m670a(), identifiers, a41.Experience.INSTANCE.m673a(pageName).m672a(), mapObj).m676a(), null, 2, null);
    }

    /* renamed from: a1 */
    public static final void m237778a1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountPresented.INSTANCE.m206759a(rq0.Event.INSTANCE.m206761a().m206760a(), rq0.Experience.INSTANCE.m206763a(pageName).m206762a()).m206758a(), action.getPayload());
    }

    /* renamed from: a2 */
    public static final void m237779a2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShareLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        rt0.Event eventM207009a = rt0.Event.INSTANCE.m207010a().m207009a();
        rt0.Experience experienceM207011a = rt0.Experience.INSTANCE.m207012a(pageName).m207011a();
        AffiliatesShareLinkAction.Analytic analytic = (AffiliatesShareLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118497a());
        interfaceC74590v.track(AffiliateTravelerShopShareSelected.INSTANCE.m207007a(eventM207009a, experienceM207011a).m207006a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: b */
    public static final void m237780b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateGenerateUploadUrlFailed.INSTANCE.m105893a(is0.Event.INSTANCE.m105895a().m105894a(), is0.Experience.INSTANCE.m105897a("Affiliate Video Upload").m105896a()).m105892a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m237781b0(InterfaceC74590v interfaceC74590v, String str, MapObj mapObj, a41.Identifiers identifiers, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip Dynamic Map";
        }
        m237777a0(interfaceC74590v, str, mapObj, identifiers);
    }

    /* renamed from: b1 */
    public static final void m237782b1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountProgramSelected.INSTANCE.m217229a(sq0.Event.INSTANCE.m217231a().m217230a(), sq0.Experience.INSTANCE.m217233a(pageName).m217232a()).m217228a(), action.getPayload());
    }

    /* renamed from: b2 */
    public static final void m237783b2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        st0.Event eventM217537a = st0.Event.INSTANCE.m217538a().m217537a();
        st0.Experience experienceM217539a = st0.Experience.INSTANCE.m217540a(pageName).m217539a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateTravelerShopSocialPlatformSelected.INSTANCE.m217536a(eventM217537a, experienceM217539a).m217535a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: c */
    public static final void m237784c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateGenerateUploadUrlSucceeded.INSTANCE.m113695a(js0.Event.INSTANCE.m113697a().m113696a(), js0.Experience.INSTANCE.m113699a("Affiliate Video Upload").m113698a()).m113694a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: c0 */
    public static final void m237785c0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripMapShareSelected.INSTANCE.m246424a(vx0.Event.INSTANCE.m246426a().m246425a(), vx0.Experience.INSTANCE.m246428a(pageName).m246427a()).m246423a(), str);
    }

    /* renamed from: c1 */
    public static final void m237786c1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent action, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateAccountSelected.INSTANCE.m233155a(tq0.Event.INSTANCE.m233157a().m233156a(), tq0.Experience.INSTANCE.m233159a(pageName).m233158a()).m233154a(), action.getPayload());
    }

    /* renamed from: c2 */
    public static final void m237787c2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateTravelerShopSucceeded.INSTANCE.m233727a(tt0.Event.INSTANCE.m233729a().m233728a(), tt0.Experience.INSTANCE.m233731a(pageName).m233730a()).m233726a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: d */
    public static final void m237788d(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesNavigateAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateVideoUploadDoneSelected affiliateVideoUploadDoneSelectedM97986a = AffiliateVideoUploadDoneSelected.INSTANCE.m97987a(hu0.Event.INSTANCE.m97989a().m97988a(), hu0.Experience.INSTANCE.m97991a(pageName).m97990a()).m97986a();
        AffiliatesNavigateAction.Analytic analytic = (AffiliatesNavigateAction.Analytic) CollectionsKt.firstOrNull(action.m117574a());
        interfaceC74590v.track(affiliateVideoUploadDoneSelectedM97986a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: d0 */
    public static /* synthetic */ void m237789d0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip Dynamic Map";
        }
        m237785c0(interfaceC74590v, str, str2);
    }

    /* renamed from: d1 */
    public static final void m237790d1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCreateLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateButtonSelected affiliateButtonSelectedM245640a = AffiliateButtonSelected.INSTANCE.m245641a(vq0.Event.INSTANCE.m245644a().m245643a(), vq0.Experience.INSTANCE.m245646a(pageName).m245645a()).m245640a();
        AffiliatesCreateLinkAction.Analytic analytic = (AffiliatesCreateLinkAction.Analytic) CollectionsKt.firstOrNull(action.m117438a());
        interfaceC74590v.track(affiliateButtonSelectedM245640a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: d2 */
    public static final void m237791d2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesSelectVideoAction action, @NotNull String pageName) {
        AffiliatesAnalyticEvent affiliatesAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateButtonSelected affiliateButtonSelectedM245640a = AffiliateButtonSelected.INSTANCE.m245641a(vq0.Event.INSTANCE.m245644a().m245643a(), vq0.Experience.INSTANCE.m245646a(pageName).m245645a()).m245640a();
        AffiliatesSelectVideoAction.Analytic analytic = (AffiliatesSelectVideoAction.Analytic) CollectionsKt.firstOrNull(action.m117737a());
        interfaceC74590v.track(affiliateButtonSelectedM245640a, (analytic == null || (affiliatesAnalyticEvent = analytic.getAffiliatesAnalyticEvent()) == null) ? null : affiliatesAnalyticEvent.getPayload());
    }

    /* renamed from: e */
    public static final void m237792e(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateSubmitVideoFailed.INSTANCE.m206919a(rs0.Event.INSTANCE.m206921a().m206920a(), rs0.Experience.INSTANCE.m206923a("Affiliate Video Upload").m206922a()).m206918a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: e0 */
    public static final void m237793e0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripMoreTripsPresented.INSTANCE.m265362a(xx0.Event.INSTANCE.m265364a().m265363a(), xx0.Experience.INSTANCE.m265366a(pageName).m265365a()).m265361a(), str);
    }

    /* renamed from: e1 */
    public static final void m237794e1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCancelAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateConfirmAccountLinkCancelSelected affiliateConfirmAccountLinkCancelSelectedM253565a = AffiliateConfirmAccountLinkCancelSelected.INSTANCE.m253566a(wq0.Event.INSTANCE.m253568a().m253567a(), wq0.Experience.INSTANCE.m253570a(pageName).m253569a()).m253565a();
        AffiliatesCancelAction.Analytic analytic = (AffiliatesCancelAction.Analytic) CollectionsKt.firstOrNull(action.m117921a());
        interfaceC74590v.track(affiliateConfirmAccountLinkCancelSelectedM253565a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: e2 */
    public static final void m237795e2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowDescriptiveLinkFormAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateUrlToggleSelected affiliateUrlToggleSelectedM30027a = AffiliateUrlToggleSelected.INSTANCE.m30028a(bu0.Event.INSTANCE.m30030a().m30029a(), bu0.Experience.INSTANCE.m30032a(pageName).m30031a()).m30027a();
        AffiliatesShowDescriptiveLinkFormAction.Analytic analytic = (AffiliatesShowDescriptiveLinkFormAction.Analytic) CollectionsKt.firstOrNull(action.m119051a());
        interfaceC74590v.track(affiliateUrlToggleSelectedM30027a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: f */
    public static final void m237796f(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateSubmitVideoSucceeded.INSTANCE.m217502a(ss0.Event.INSTANCE.m217504a().m217503a(), ss0.Experience.INSTANCE.m217506a("Affiliate Video Upload").m217505a()).m217501a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: f0 */
    public static /* synthetic */ void m237797f0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237793e0(interfaceC74590v, str, str2);
    }

    /* renamed from: f1 */
    public static final void m237798f1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesLinkAccountAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateConfirmAccountLinkContinueSelected affiliateConfirmAccountLinkContinueSelectedM263492a = AffiliateConfirmAccountLinkContinueSelected.INSTANCE.m263493a(xq0.Event.INSTANCE.m263495a().m263494a(), xq0.Experience.INSTANCE.m263497a(pageName).m263496a()).m263492a();
        AffiliatesLinkAccountAction.Analytic analytic = (AffiliatesLinkAccountAction.Analytic) CollectionsKt.firstOrNull(action.m119294a());
        interfaceC74590v.track(affiliateConfirmAccountLinkContinueSelectedM263492a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: f2 */
    public static final void m237799f2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowCreateTagFormAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateUrlToggleSelected affiliateUrlToggleSelectedM30027a = AffiliateUrlToggleSelected.INSTANCE.m30028a(bu0.Event.INSTANCE.m30030a().m30029a(), bu0.Experience.INSTANCE.m30032a(pageName).m30031a()).m30027a();
        AffiliatesShowCreateTagFormAction.Analytic analytic = (AffiliatesShowCreateTagFormAction.Analytic) CollectionsKt.firstOrNull(action.m118655a());
        interfaceC74590v.track(affiliateUrlToggleSelectedM30027a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: g */
    public static final void m237800g(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, AffiliateTravelerSurveyPresented.INSTANCE.m239483a(ut0.Event.INSTANCE.m239485a().m239484a(), ut0.Experience.INSTANCE.m239487a("Travel Shop").m239486a()).m239482a(), null, 2, null);
    }

    /* renamed from: g0 */
    public static final void m237801g0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripsNavSelected.INSTANCE.m133484a(ky0.Event.INSTANCE.m133486a().m133485a(), ky0.Experience.INSTANCE.m133488a(pageName).m133487a()).m133483a(), str);
    }

    /* renamed from: g1 */
    public static final void m237802g1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateConfirmAccountLinkFailed.INSTANCE.m269727a(yq0.Event.INSTANCE.m269729a().m269728a(), yq0.Experience.INSTANCE.m269731a(pageName).m269730a()).m269726a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: g2 */
    public static final void m237803g2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowVanityLinkFormAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateUrlToggleSelected affiliateUrlToggleSelectedM30027a = AffiliateUrlToggleSelected.INSTANCE.m30028a(bu0.Event.INSTANCE.m30030a().m30029a(), bu0.Experience.INSTANCE.m30032a(pageName).m30031a()).m30027a();
        AffiliatesShowVanityLinkFormAction.Analytic analytic = (AffiliatesShowVanityLinkFormAction.Analytic) CollectionsKt.firstOrNull(action.m117863a());
        interfaceC74590v.track(affiliateUrlToggleSelectedM30027a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: h */
    public static final void m237804h(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateTravelerViewMoreCardSelected affiliateTravelerViewMoreCardSelectedM246021a = AffiliateTravelerViewMoreCardSelected.INSTANCE.m246022a(vt0.Event.INSTANCE.m246024a().m246023a(), vt0.Experience.INSTANCE.m246026a(pageName).m246025a()).m246021a();
        AffiliatesInwardLinkAction.Analytic analytic = (AffiliatesInwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m79414a());
        interfaceC74590v.track(affiliateTravelerViewMoreCardSelectedM246021a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m237805h0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237801g0(interfaceC74590v, str, str2);
    }

    /* renamed from: h1 */
    public static final void m237806h1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateConfirmAccountLinkSucceeded.INSTANCE.m277779a(zq0.Event.INSTANCE.m277781a().m277780a(), zq0.Experience.INSTANCE.m277783a(pageName).m277782a()).m277778a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: h2 */
    public static final void m237807h2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        uu0.Event eventM239564a = uu0.Event.INSTANCE.m239565a().m239564a();
        uu0.Experience experienceM239566a = uu0.Experience.INSTANCE.m239567a(pageName).m239566a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        interfaceC74590v.track(AffiliateViewstatsClosedSelected.INSTANCE.m239563a(eventM239564a, experienceM239566a).m239562a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: i */
    public static final void m237808i(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateTravelerViewMoreCloseSelected affiliateTravelerViewMoreCloseSelectedM255853a = AffiliateTravelerViewMoreCloseSelected.INSTANCE.m255854a(wt0.Event.INSTANCE.m255856a().m255855a(), wt0.Experience.INSTANCE.m255858a(pageName).m255857a()).m255853a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        interfaceC74590v.track(affiliateTravelerViewMoreCloseSelectedM255853a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: i0 */
    public static final void m237809i0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripPoiSaveSelected.INSTANCE.m279377a(zx0.Event.INSTANCE.m279379a().m279378a(), zx0.Experience.INSTANCE.m279381a(pageName).m279380a()).m279376a(), str);
    }

    /* renamed from: i1 */
    public static final void m237810i1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCopyLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateCopyButtonSelected affiliateCopyButtonSelectedM24094a = AffiliateCopyButtonSelected.INSTANCE.m24095a(ar0.Event.INSTANCE.m24097a().m24096a(), ar0.Experience.INSTANCE.m24099a(pageName).m24098a()).m24094a();
        AffiliatesCopyLinkAction.Analytic analytic = (AffiliatesCopyLinkAction.Analytic) CollectionsKt.firstOrNull(action.m119247a());
        interfaceC74590v.track(affiliateCopyButtonSelectedM24094a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: i2 */
    public static final void m237811i2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateViewstatsFailed.INSTANCE.m246119a(vu0.Event.INSTANCE.m246121a().m246120a(), vu0.Experience.INSTANCE.m246123a(pageName).m246122a()).m246118a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: j */
    public static final void m237812j(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateTravelerViewMoreFailed.INSTANCE.m264291a(xt0.Event.INSTANCE.m264293a().m264292a(), xt0.Experience.INSTANCE.m264295a("Explore Travel Shops").m264294a()).m264290a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m237813j0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237809i0(interfaceC74590v, str, str2);
    }

    /* renamed from: j1 */
    public static final void m237814j1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        dr0.Event eventM67379a = dr0.Event.INSTANCE.m67380a().m67379a();
        dr0.Experience experienceM67381a = dr0.Experience.INSTANCE.m67382a(pageName).m67381a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(AffiliateCreatelinkClosedSelected.INSTANCE.m67378a(eventM67379a, experienceM67381a).m67377a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: j2 */
    public static final void m237815j2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateViewstatsSucceeded.INSTANCE.m256056a(wu0.Event.INSTANCE.m256058a().m256057a(), wu0.Experience.INSTANCE.m256060a(pageName).m256059a()).m256055a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: k */
    public static final void m237816k(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateTravelerViewMorePresented.INSTANCE.m270353a(yt0.Event.INSTANCE.m270355a().m270354a(), yt0.Experience.INSTANCE.m270357a("Explore Travel Shops").m270356a()).m270352a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: k0 */
    public static final void m237817k0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripPoiSelected.INSTANCE.m25979a(ay0.Event.INSTANCE.m25981a().m25980a(), ay0.Experience.INSTANCE.m25983a(pageName).m25982a()).m25978a(), str);
    }

    /* renamed from: k1 */
    public static final void m237818k1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCreateLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        er0.Event eventM75712a = er0.Event.INSTANCE.m75713a().m75712a();
        er0.Experience experienceM75714a = er0.Experience.INSTANCE.m75715a(pageName).m75714a();
        AffiliatesCreateLinkAction.Analytic analytic = (AffiliatesCreateLinkAction.Analytic) CollectionsKt.firstOrNull(action.m117438a());
        interfaceC74590v.track(AffiliateCreatelinkLinkSelected.INSTANCE.m75711a(eventM75712a, experienceM75714a).m75710a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: k2 */
    public static final void m237819k2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCancelAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateSignInCancelSelected affiliateSignInCancelSelectedM182492a = AffiliateSignInCancelSelected.INSTANCE.m182493a(os0.Event.INSTANCE.m182495a().m182494a(), os0.Experience.INSTANCE.m182497a(pageName).m182496a()).m182492a();
        AffiliatesCancelAction.Analytic analytic = (AffiliatesCancelAction.Analytic) CollectionsKt.firstOrNull(action.m117921a());
        interfaceC74590v.track(affiliateSignInCancelSelectedM182492a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: l */
    public static final void m237820l(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShareLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateTravelerViewMoreShareSelected affiliateTravelerViewMoreShareSelectedM25127a = AffiliateTravelerViewMoreShareSelected.INSTANCE.m25128a(au0.Event.INSTANCE.m25130a().m25129a(), au0.Experience.INSTANCE.m25132a(pageName).m25131a()).m25127a();
        AffiliatesShareLinkAction.Analytic analytic = (AffiliatesShareLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118497a());
        interfaceC74590v.track(affiliateTravelerViewMoreShareSelectedM25127a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m237821l0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237817k0(interfaceC74590v, str, str2);
    }

    /* renamed from: l1 */
    public static final void m237822l1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCreatelinkSucceeded.INSTANCE.m83107a(fr0.Event.INSTANCE.m83109a().m83108a(), fr0.Experience.INSTANCE.m83111a(pageName).m83110a()).m83106a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: l2 */
    public static final void m237823l2(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateConfirmAccountLinkSucceeded.INSTANCE.m277779a(zq0.Event.INSTANCE.m277781a().m277780a(), zq0.Experience.INSTANCE.m277783a(pageName).m277782a()).m277778a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: m */
    public static final void m237824m(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesBackAction action) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        du0.Event eventM68141a = du0.Event.INSTANCE.m68142a().m68141a();
        du0.Experience experienceM68143a = du0.Experience.INSTANCE.m68144a("Affiliate Video Upload").m68143a();
        AffiliatesBackAction.Analytic analytic = (AffiliatesBackAction.Analytic) CollectionsKt.firstOrNull(action.m119735a());
        interfaceC74590v.track(AffiliateVideoUploadCancelUploadSelected.INSTANCE.m68140a(eventM68141a, experienceM68143a).m68139a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: m0 */
    public static final void m237825m0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(ProductSelected.INSTANCE.m108390a(j81.Event.INSTANCE.m108386a().m108385a(), j81.Experience.INSTANCE.m108388a(pageName).m108387a()).m108389a(), str);
    }

    /* renamed from: m1 */
    public static final void m237826m1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCreateTagSaveFailed.INSTANCE.m29672a(br0.Event.INSTANCE.m29674a().m29673a(), br0.Experience.INSTANCE.m29676a(pageName).m29675a()).m29671a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: m2 */
    public static final void m237827m2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormLinkSelected.INSTANCE.m144080a(m01.Event.INSTANCE.m144076a().m144074a("affiliate_error_view_closed.selected").m144075b(), m01.Experience.INSTANCE.m144078a("Affiliate Generic Error View").m144077a()).m144079a(), null, 2, null);
    }

    /* renamed from: n */
    public static final void m237828n(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesBackAction action) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        AffiliateVideoUploadChangeVideoSelected affiliateVideoUploadChangeVideoSelectedM76320a = AffiliateVideoUploadChangeVideoSelected.INSTANCE.m76321a(eu0.Event.INSTANCE.m76323a().m76322a(), eu0.Experience.INSTANCE.m76325a("Affiliate Video Upload").m76324a()).m76320a();
        AffiliatesBackAction.Analytic analytic = (AffiliatesBackAction.Analytic) CollectionsKt.firstOrNull(action.m119735a());
        interfaceC74590v.track(affiliateVideoUploadChangeVideoSelectedM76320a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: n0 */
    public static /* synthetic */ void m237829n0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237825m0(interfaceC74590v, str, str2);
    }

    /* renamed from: n1 */
    public static final void m237830n1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCreateTagSaveSucceeded.INSTANCE.m59935a(cr0.Event.INSTANCE.m59937a().m59936a(), cr0.Experience.INSTANCE.m59939a(pageName).m59938a()).m59934a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: n2 */
    public static final void m237831n2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormPresented.INSTANCE.m222932a(t01.Event.INSTANCE.m222926a().m222924a("affiliate_error_view.succeeded").m222925b(), t01.Experience.INSTANCE.m222928a("Affiliate Generic Error View").m222927a(), Form.INSTANCE.m222930a("Affiliate Generic Error View", "affiliate_error_view.succeeded").m222929a()).m222931a(), null, 2, null);
    }

    /* renamed from: o */
    public static final void m237832o(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesInteractionAnalyticEvent, "affiliatesInteractionAnalyticEvent");
        interfaceC74590v.track(AffiliateVideoUploadCloseFaqSelected.INSTANCE.m83426a(fu0.Event.INSTANCE.m83428a().m83427a(), fu0.Experience.INSTANCE.m83430a("Affiliate Video Upload").m83429a()).m83425a(), affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: o0 */
    public static final void m237833o0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(PropertyFavouriteRemoved.INSTANCE.m186881a(p91.Event.INSTANCE.m186877a().m186876a(), p91.Experience.INSTANCE.m186879a(pageName).m186878a()).m186880a(), str);
    }

    /* renamed from: o1 */
    public static final void m237834o1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesTextFieldSelectionAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateCreatorCollectionFormFieldSelected affiliateCreatorCollectionFormFieldSelectedM142350a = AffiliateCreatorCollectionFormFieldSelected.INSTANCE.m142351a(lr0.Event.INSTANCE.m142353a().m142352a(), lr0.Experience.INSTANCE.m142355a(pageName).m142354a()).m142350a();
        AffiliatesTextFieldSelectionAction.Analytic analytic = (AffiliatesTextFieldSelectionAction.Analytic) CollectionsKt.firstOrNull(action.m119199a());
        interfaceC74590v.track(affiliateCreatorCollectionFormFieldSelectedM142350a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: o2 */
    public static final void m237835o2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormLinkSelected.INSTANCE.m144080a(m01.Event.INSTANCE.m144076a().m144074a("affiliates_pos_error_view_closed.selected").m144075b(), m01.Experience.INSTANCE.m144078a("Affiliate POS Error View").m144077a()).m144079a(), null, 2, null);
    }

    /* renamed from: p */
    public static final void m237836p(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        AffiliateVideoUploadCloseSelected affiliateVideoUploadCloseSelectedM91629a = AffiliateVideoUploadCloseSelected.INSTANCE.m91630a(gu0.Event.INSTANCE.m91632a().m91631a(), gu0.Experience.INSTANCE.m91634a("Affiliate Video Upload").m91633a()).m91629a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(affiliateVideoUploadCloseSelectedM91629a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: p0 */
    public static /* synthetic */ void m237837p0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237833o0(interfaceC74590v, str, str2);
    }

    /* renamed from: p1 */
    public static /* synthetic */ void m237838p1(InterfaceC74590v interfaceC74590v, AffiliatesTextFieldSelectionAction affiliatesTextFieldSelectionAction, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "";
        }
        m237834o1(interfaceC74590v, affiliatesTextFieldSelectionAction, str);
    }

    /* renamed from: p2 */
    public static final void m237839p2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormLinkSelected.INSTANCE.m144080a(m01.Event.INSTANCE.m144076a().m144074a("affiliates_pos_error_view_i_will_do_it_later.selected").m144075b(), m01.Experience.INSTANCE.m144078a("Affiliate POS Error View").m144077a()).m144079a(), null, 2, null);
    }

    /* renamed from: q */
    public static final void m237840q(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowDialogAction affiliatesShowDialogAction) {
        AffiliateAnalyticEvent affiliateAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesShowDialogAction, "affiliatesShowDialogAction");
        AffiliateVideoUploadCloseSelected affiliateVideoUploadCloseSelectedM91629a = AffiliateVideoUploadCloseSelected.INSTANCE.m91630a(gu0.Event.INSTANCE.m91632a().m91631a(), gu0.Experience.INSTANCE.m91634a("Affiliate Video Upload").m91633a()).m91629a();
        AffiliatesShowDialogAction.Analytic analytic = (AffiliatesShowDialogAction.Analytic) CollectionsKt.firstOrNull(affiliatesShowDialogAction.m119439a());
        interfaceC74590v.track(affiliateVideoUploadCloseSelectedM91629a, (analytic == null || (affiliateAnalyticEvent = analytic.getAffiliateAnalyticEvent()) == null) ? null : affiliateAnalyticEvent.getPayload());
    }

    /* renamed from: q0 */
    public static final void m237841q0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(PropertyFavouriteApplied.INSTANCE.m168809a(n91.Event.INSTANCE.m168805a().m168804a(), n91.Experience.INSTANCE.m168807a(pageName).m168806a()).m168808a(), str);
    }

    /* renamed from: q1 */
    public static final void m237842q1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCancelAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateCustomUrlCancelSelected affiliateCustomUrlCancelSelectedM24982a = AffiliateCustomUrlCancelSelected.INSTANCE.m24983a(as0.Event.INSTANCE.m24985a().m24984a(), as0.Experience.INSTANCE.m24987a(pageName).m24986a()).m24982a();
        AffiliatesCancelAction.Analytic analytic = (AffiliatesCancelAction.Analytic) CollectionsKt.firstOrNull(action.m117921a());
        interfaceC74590v.track(affiliateCustomUrlCancelSelectedM24982a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: q2 */
    public static final void m237843q2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormLinkSelected.INSTANCE.m144080a(m01.Event.INSTANCE.m144076a().m144074a("affiliates_pos_error_view_go_to_settings.selected").m144075b(), m01.Experience.INSTANCE.m144078a("Affiliate POS Error View").m144077a()).m144079a(), null, 2, null);
    }

    /* renamed from: r */
    public static final void m237844r(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        cu0.Event eventM60613a = cu0.Event.INSTANCE.m60614a().m60613a();
        cu0.Experience experienceM60615a = cu0.Experience.INSTANCE.m60616a("Affiliate Video Upload").m60615a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateVideoContentGuidelinesSelected.INSTANCE.m60612a(eventM60613a, experienceM60615a).m60611a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: r0 */
    public static /* synthetic */ void m237845r0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237841q0(interfaceC74590v, str, str2);
    }

    /* renamed from: r1 */
    public static final void m237846r1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCustomUrlIncludeDatesSelected.INSTANCE.m29797a(bs0.Event.INSTANCE.m29799a().m29798a(), bs0.Experience.INSTANCE.m29801a(pageName).m29800a()).m29796a(), affiliatesAnalyticEvent.getPayload());
    }

    /* renamed from: r2 */
    public static final void m237847r2(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FormPresented.INSTANCE.m222932a(t01.Event.INSTANCE.m222926a().m222924a("affiliates_pos_error_view.succeeded").m222925b(), t01.Experience.INSTANCE.m222928a("Affiliate POS Error View").m222927a(), Form.INSTANCE.m222930a("Affiliate POS Error View", "affiliates_pos_error_view.succeeded").m222929a()).m222931a(), null, 2, null);
    }

    /* renamed from: s */
    public static final void m237848s(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        interfaceC74590v.track(AffiliateVideoUploadFormFailed.INSTANCE.m106243a(iu0.Event.INSTANCE.m106245a().m106244a(), iu0.Experience.INSTANCE.m106247a("Affiliate Video Upload").m106246a()).m106242a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: s0 */
    public static final void m237849s0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripRestaurantSaveSelected.INSTANCE.m30474a(by0.Event.INSTANCE.m30476a().m30475a(), by0.Experience.INSTANCE.m30478a(pageName).m30477a()).m30473a(), str);
    }

    /* renamed from: s1 */
    public static final void m237850s1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCustomUrlSaveFailed.INSTANCE.m60366a(cs0.Event.INSTANCE.m60368a().m60367a(), cs0.Experience.INSTANCE.m60370a(pageName).m60369a()).m60365a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: t */
    public static final void m237851t(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesSelectVideoAction affiliatesSelectVideoAction) {
        AffiliatesAnalyticEvent affiliatesAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesSelectVideoAction, "affiliatesSelectVideoAction");
        AffiliateVideoUploadItemSelected affiliateVideoUploadItemSelectedM114274a = AffiliateVideoUploadItemSelected.INSTANCE.m114275a(ju0.Event.INSTANCE.m114277a().m114276a(), ju0.Experience.INSTANCE.m114279a("Affiliate Video Upload").m114278a()).m114274a();
        AffiliatesSelectVideoAction.Analytic analytic = (AffiliatesSelectVideoAction.Analytic) CollectionsKt.firstOrNull(affiliatesSelectVideoAction.m117737a());
        interfaceC74590v.track(affiliateVideoUploadItemSelectedM114274a, (analytic == null || (affiliatesAnalyticEvent = analytic.getAffiliatesAnalyticEvent()) == null) ? null : affiliatesAnalyticEvent.getPayload());
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m237852t0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237849s0(interfaceC74590v, str, str2);
    }

    /* renamed from: t1 */
    public static final void m237853t1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesVanityLinkSaveAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AffiliateCustomUrlSaveSelected affiliateCustomUrlSaveSelectedM67570a = AffiliateCustomUrlSaveSelected.INSTANCE.m67571a(ds0.Event.INSTANCE.m67573a().m67572a(), ds0.Experience.INSTANCE.m67575a(pageName).m67574a()).m67570a();
        AffiliatesVanityLinkSaveAction.Analytic analytic = (AffiliatesVanityLinkSaveAction.Analytic) CollectionsKt.firstOrNull(action.m119459a());
        interfaceC74590v.track(affiliateCustomUrlSaveSelectedM67570a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: u */
    public static final void m237854u(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction action) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        ku0.Event eventM132870a = ku0.Event.INSTANCE.m132871a().m132870a();
        ku0.Experience experienceM132872a = ku0.Experience.INSTANCE.m132873a("Affiliate Video Upload").m132872a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(action.m117176a());
        interfaceC74590v.track(AffiliateVideoUploadKeepVideoSelected.INSTANCE.m132869a(eventM132870a, experienceM132872a).m132868a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: u0 */
    public static final void m237855u0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripRestaurantSelected.INSTANCE.m61355a(cy0.Event.INSTANCE.m61357a().m61356a(), cy0.Experience.INSTANCE.m61359a(pageName).m61358a()).m61354a(), str);
    }

    /* renamed from: u1 */
    public static final void m237856u1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateCustomUrlSaveSucceeded.INSTANCE.m76099a(es0.Event.INSTANCE.m76101a().m76100a(), es0.Experience.INSTANCE.m76103a(pageName).m76102a()).m76098a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: v */
    public static final void m237857v(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesInteractionAnalyticEvent, "affiliatesInteractionAnalyticEvent");
        interfaceC74590v.track(AffiliateVideoUploadOpenFaqSelected.INSTANCE.m143177a(lu0.Event.INSTANCE.m143179a().m143178a(), lu0.Experience.INSTANCE.m143181a("Affiliate Video Upload").m143180a()).m143176a(), affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: v0 */
    public static /* synthetic */ void m237858v0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237855u0(interfaceC74590v, str, str2);
    }

    /* renamed from: v1 */
    public static final void m237859v1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesDownloadImageAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        fs0.Event eventM83258a = fs0.Event.INSTANCE.m83259a().m83258a();
        fs0.Experience experienceM83260a = fs0.Experience.INSTANCE.m83261a(pageName).m83260a();
        AffiliatesDownloadImageAction.Analytic analytic = (AffiliatesDownloadImageAction.Analytic) CollectionsKt.firstOrNull(action.m120137a());
        interfaceC74590v.track(AffiliateDownloadPhotoSelected.INSTANCE.m83257a(eventM83258a, experienceM83260a).m83256a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: w */
    public static final void m237860w(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        AffiliateVideoUploadRequirementsInfoCloseSelected affiliateVideoUploadRequirementsInfoCloseSelectedM166918a = AffiliateVideoUploadRequirementsInfoCloseSelected.INSTANCE.m166919a(mu0.Event.INSTANCE.m166921a().m166920a(), mu0.Experience.INSTANCE.m166923a("Affiliate Video Upload").m166922a()).m166918a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(affiliateVideoUploadRequirementsInfoCloseSelectedM166918a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: w0 */
    public static final void m237861w0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripSeeLessSelected.INSTANCE.m69619a(dy0.Event.INSTANCE.m69621a().m69620a(), dy0.Experience.INSTANCE.m69623a(pageName).m69622a()).m69618a(), str);
    }

    /* renamed from: w1 */
    public static final void m237862w1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesBackAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        gs0.Event eventM91445a = gs0.Event.INSTANCE.m91446a().m91445a();
        gs0.Experience experienceM91447a = gs0.Experience.INSTANCE.m91448a(pageName).m91447a();
        AffiliatesBackAction.Analytic analytic = (AffiliatesBackAction.Analytic) CollectionsKt.firstOrNull(action.m119735a());
        interfaceC74590v.track(AffiliateDownloadPhotosNavSelected.INSTANCE.m91444a(eventM91445a, experienceM91447a).m91443a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: x */
    public static final void m237863x(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesShowDialogAction affiliatesShowDialogAction) {
        AffiliateAnalyticEvent affiliateAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesShowDialogAction, "affiliatesShowDialogAction");
        AffiliateVideoUploadRequirementsInfoSelected affiliateVideoUploadRequirementsInfoSelectedM175259a = AffiliateVideoUploadRequirementsInfoSelected.INSTANCE.m175260a(nu0.Event.INSTANCE.m175262a().m175261a(), nu0.Experience.INSTANCE.m175264a("Affiliate Video Upload").m175263a()).m175259a();
        AffiliatesShowDialogAction.Analytic analytic = (AffiliatesShowDialogAction.Analytic) CollectionsKt.firstOrNull(affiliatesShowDialogAction.m119439a());
        interfaceC74590v.track(affiliateVideoUploadRequirementsInfoSelectedM175259a, (analytic == null || (affiliateAnalyticEvent = analytic.getAffiliateAnalyticEvent()) == null) ? null : affiliateAnalyticEvent.getPayload());
    }

    /* renamed from: x0 */
    public static /* synthetic */ void m237864x0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237861w0(interfaceC74590v, str, str2);
    }

    /* renamed from: x1 */
    public static final void m237865x1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesOutwardLinkAction action, @NotNull String pageName) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        hs0.Event eventM97640a = hs0.Event.INSTANCE.m97641a().m97640a();
        hs0.Experience experienceM97642a = hs0.Experience.INSTANCE.m97643a(pageName).m97642a();
        AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(action.m118372a());
        interfaceC74590v.track(AffiliateDownloadTermsConditionsSelected.INSTANCE.m97639a(eventM97640a, experienceM97642a).m97638a(), (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: y */
    public static final void m237866y(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
        AffiliateVideoUploadResumeUploadSelected affiliateVideoUploadResumeUploadSelectedM182658a = AffiliateVideoUploadResumeUploadSelected.INSTANCE.m182659a(ou0.Event.INSTANCE.m182661a().m182660a(), ou0.Experience.INSTANCE.m182663a("Affiliate Video Upload").m182662a()).m182658a();
        AffiliatesCloseAction.Analytic analytic = (AffiliatesCloseAction.Analytic) CollectionsKt.firstOrNull(affiliatesCloseAction.m117176a());
        interfaceC74590v.track(affiliateVideoUploadResumeUploadSelectedM182658a, (analytic == null || (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) == null) ? null : affiliatesInteractionAnalyticEvent.getPayload());
    }

    /* renamed from: y0 */
    public static final void m237867y0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(CuratedTripSeeMoreSelected.INSTANCE.m77398a(ey0.Event.INSTANCE.m77400a().m77399a(), ey0.Experience.INSTANCE.m77402a(pageName).m77401a()).m77397a(), str);
    }

    /* renamed from: y1 */
    public static final void m237868y1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateInitiateAccountLinkFailed.INSTANCE.m131197a(ks0.Event.INSTANCE.m131199a().m131198a(), ks0.Experience.INSTANCE.m131201a(pageName).m131200a()).m131196a(), affiliatesImpressionAnalyticEvent.getPayload());
    }

    /* renamed from: z */
    public static final void m237869z(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesSubmitAction affiliatesSubmitAction, String str, String str2) {
        AffiliateAnalyticEvent affiliateAnalyticEvent;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesSubmitAction, "affiliatesSubmitAction");
        pu0.Event eventM190556a = pu0.Event.INSTANCE.m190557a().m190556a();
        pu0.Experience experienceM190558a = pu0.Experience.INSTANCE.m190559a("Affiliate Video Upload").m190558a();
        pu0.VideoListItem[] videoListItemArr = {pu0.VideoListItem.INSTANCE.m190563a().m190562c(str).m190561b(str2).m190560a()};
        AffiliateVideoUploadSubmitItemSelected affiliateVideoUploadSubmitItemSelectedM190554a = AffiliateVideoUploadSubmitItemSelected.INSTANCE.m190555a(eventM190556a, experienceM190558a).m190554a();
        affiliateVideoUploadSubmitItemSelectedM190554a.m190553a(videoListItemArr);
        AffiliatesSubmitAction.Analytic analytic = (AffiliatesSubmitAction.Analytic) CollectionsKt.firstOrNull(affiliatesSubmitAction.m120032a());
        interfaceC74590v.track(affiliateVideoUploadSubmitItemSelectedM190554a, (analytic == null || (affiliateAnalyticEvent = analytic.getAffiliateAnalyticEvent()) == null) ? null : affiliateAnalyticEvent.getPayload());
    }

    /* renamed from: z0 */
    public static /* synthetic */ void m237870z0(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Curated Trip";
        }
        m237867y0(interfaceC74590v, str, str2);
    }

    /* renamed from: z1 */
    public static final void m237871z1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(AffiliateInitiateAccountLinkSucceeded.INSTANCE.m142500a(ls0.Event.INSTANCE.m142502a().m142501a(), ls0.Experience.INSTANCE.m142504a(pageName).m142503a()).m142499a(), affiliatesImpressionAnalyticEvent.getPayload());
    }
}
