package kotlin;

import a01.FormDropdownSelected;
import a11.FormSubmitted;
import a91.ProfileImageUploadCancelSelected;
import ae1.UserAccountDeleteSelected;
import b91.ProfileImageUploadChooseNewPhotoSelected;
import be1.UserAccountEditSelected;
import bw0.CallClosed;
import c01.FormFailed;
import c31.LegalLinksSelected;
import c91.ProfileImageUploadCompleteCloseSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import cw0.CallInitiated;
import d91.ProfileImageUploadCompletePresented;
import de1.UserAccountHelpViewed;
import e11.FormSucceeded;
import e91.ProfileImageUploadCompleteSelected;
import f91.ProfileImageUploadErrorBackSelected;
import fe1.UserAccountLegalViewed;
import g01.FormFieldInputted;
import g91.ProfileImageUploadErrorCancelSelected;
import ge1.UserAccountProfileViewed;
import gq0.AccountSupportSelected;
import h11.FormToggleSelected;
import h91.ProfileImageUploadErrorChooseNewPhotoSelected;
import i91.ProfileImageUploadErrorPresented;
import ic1.SignInSelected;
import ie1.UserAccountSettingsViewed;
import j91.ProfileImageUploadPresented;
import java.util.Map;
import je1.UserAccountSignInInitiated;
import k41.OneKeySelected;
import k91.ProfileMobileNumberSelected;
import kd1.UnauthenticatedUserAccountPresented;
import ke1.UserAccountSignOutClosed;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l91.ProfileNumberNotConfirmedPresented;
import le1.UserAccountSignOutPresented;
import m81.ProfileAdditionalTravelersAdded;
import me1.UserAccountSignOutSelected;
import n81.ProfileAdditionalTravelersNamesClosed;
import ne1.UserAccountTabPresented;
import nv0.BrandPreferencesViewed;
import ny0.DeleteMobileNumberClosed;
import o81.ProfileAdditionalTravelersNamesOpened;
import od1.UserAccountCardSelected;
import oe1.UserAccountTabSelected;
import org.jetbrains.annotations.NotNull;
import ov0.BrandTabSelected;
import p81.ProfileAdditionalTravelersNamesPresented;
import pd1.UserAccountClearClosed;
import py0.DeleteMobileNumberFailed;
import q81.ProfileAdditionalTravelersSelected;
import qd1.UserAccountClearSelected;
import qe1.UserAccountViewed;
import r01.FormPresented;
import r81.ProfileEditEmailSelected;
import rd1.UserAccountClearSubmitted;
import rx0.CreateAccountSelected;
import ry0.DeleteMobileNumberPresented;
import s81.ProfileImageAdjustBackSelected;
import sd1.UserAccountCommunicationsClosed;
import sz0.FormCheckboxDeselected;
import t81.ProfileImageAdjustCancelSelected;
import td1.UserAccountCommunicationsFailed;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileCheckboxAnalyticEvent;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfilePageViewAnalyticEvent;
import u81.ProfileImageAdjustChooseNewPhotoSelected;
import uy0.DeleteMobileNumberSubmitted;
import v81.ProfileImageAdjustPresented;
import vd1.UserAccountCommunicationsPresented;
import vz0.FormCheckboxSelected;
import w81.ProfileImageAdjustSaveSelected;
import wd1.Experience;
import wd1.UserAccountCommunicationsSelected;
import wy0.DeleteMobileNumberSucceeded;
import x81.ProfileImageAdjustZoomPanSelected;
import xd1.UserAccountCommunicationsSubmitted;
import xw0.CommunicationPreferencesCheckboxDeselected;
import y81.ProfileImageUploadAddPhotoSelected;
import yd1.UserAccountCommunicationsSucceeded;
import yw0.CommunicationPreferencesCheckboxSelected;
import yz0.FormClosed;
import z81.ProfileImageUploadBackSelected;
import zd1.UserAccountCommunicationsViewed;

/* compiled from: ClickstreamExtensions.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a1\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0002\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007*\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\" \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"", "T", "", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/Object;)Ljava/lang/Object;", "Ltm/u1;", "Lcom/eg/clickstream/schema_v5/Event;", "b", "(Ltm/u1;)Lcom/eg/clickstream/schema_v5/Event;", "Ltm/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/s3;)Lcom/eg/clickstream/schema_v5/Event;", "Ltm/o9;", "e", "(Ltm/o9;)Lcom/eg/clickstream/schema_v5/Event;", "Ltm/n8;", "d", "(Ltm/n8;)Lcom/eg/clickstream/schema_v5/Event;", "Ltm/za;", PhoneLaunchActivity.TAG, "(Ltm/za;)Lcom/eg/clickstream/schema_v5/Event;", "", "", "Ljava/util/Map;", "eventMap", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv1.c */
/* loaded from: classes18.dex */
public final class C88646c {

    /* renamed from: a */
    @NotNull
    public static final Map<String, Event> f366729a = C41077t.m123594n(TuplesKt.m122991a("user_account.viewed", new UserAccountViewed(new qe1.Event(null, null, null, 7, null))), TuplesKt.m122991a("profile_image_upload.presented", new ProfileImageUploadPresented(new j91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_add_photo.selected", new ProfileImageUploadAddPhotoSelected(new y81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_choose_new_photo.selected", new ProfileImageUploadChooseNewPhotoSelected(new b91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_cancel.selected", new ProfileImageUploadCancelSelected(new a91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust.presented", new ProfileImageAdjustPresented(new v81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust_choose_new_photo.selected", new ProfileImageAdjustChooseNewPhotoSelected(new u81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust_cancel.selected", new ProfileImageAdjustCancelSelected(new t81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust_back.selected", new ProfileImageAdjustBackSelected(new s81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust_save.selected", new ProfileImageAdjustSaveSelected(new w81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_back.selected", new ProfileImageUploadBackSelected(new z81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_error.presented", new ProfileImageUploadErrorPresented(new i91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_error_back.selected", new ProfileImageUploadErrorBackSelected(new f91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_error_cancel.selected", new ProfileImageUploadErrorCancelSelected(new g91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_error_choose_new_photo.selected", new ProfileImageUploadErrorChooseNewPhotoSelected(new h91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_complete_close.selected", new ProfileImageUploadCompleteCloseSelected(new c91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_complete.presented", new ProfileImageUploadCompletePresented(new d91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_upload_complete.selected", new ProfileImageUploadCompleteSelected(new e91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_image_adjust_zoom_pan.selected", new ProfileImageAdjustZoomPanSelected(new x81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_tab.selected", new UserAccountTabSelected(new oe1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_tab.presented", new UserAccountTabPresented(new ne1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_sign_out.selected", new UserAccountSignOutSelected(new me1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_sign_out.presented", new UserAccountSignOutPresented(new le1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_sign_out.closed", new UserAccountSignOutClosed(new ke1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_edit.selected", new UserAccountEditSelected(new be1.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_sign_in.initiated", new UserAccountSignInInitiated(new je1.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_in.selected", new SignInSelected(new ic1.Event(null, null, null, 7, null))), TuplesKt.m122991a("create_account.selected", new CreateAccountSelected(new rx0.Event(null, null, null, 7, null))), TuplesKt.m122991a("unauthenticated_user_account.presented", new UnauthenticatedUserAccountPresented(new kd1.Event(null, null, null, 7, null))), TuplesKt.m122991a("form.presented", new FormPresented(new r01.Event(null, null, null, 7, null))), TuplesKt.m122991a("form.closed", new FormClosed(new yz0.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_card.selected", new UserAccountCardSelected(new od1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_checkbox.selected", new FormCheckboxSelected(new vz0.Event(null, null, null, 7, null))), TuplesKt.m122991a("form_checkbox.deselected", new FormCheckboxDeselected(new sz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_additional_travelers_names.opened", new ProfileAdditionalTravelersNamesOpened(new o81.Event(null, null, null, 7, null))), TuplesKt.m122991a("profile_additional_travelers_names.closed", new ProfileAdditionalTravelersNamesClosed(new n81.Event(null, null, null, 7, null))), TuplesKt.m122991a("form_dropdown.selected", new FormDropdownSelected(new a01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_toggle.selected", new FormToggleSelected(new h11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_additional_travelers.added", new ProfileAdditionalTravelersAdded(new m81.Event(null, null, null, 7, null))), TuplesKt.m122991a("profile_additional_travelers.selected", new ProfileAdditionalTravelersSelected(new q81.Event(null, null, null, 7, null))), TuplesKt.m122991a("profile_additional_travelers_names.presented", new ProfileAdditionalTravelersNamesPresented(new p81.Event(null, null, null, 7, null))), TuplesKt.m122991a("form.succeeded", new FormSucceeded(new e11.Event(null, null, null, 7, null))), TuplesKt.m122991a("form.submitted", new FormSubmitted(new a11.Event(null, null, null, 7, null))), TuplesKt.m122991a("form.failed", new FormFailed(new c01.Event(null, null, null, 7, null))), TuplesKt.m122991a("form_field.inputted", new FormFieldInputted(new g01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_delete.selected", new UserAccountDeleteSelected(new ae1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_clear.selected", new UserAccountClearSelected(new qd1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_clear.closed", new UserAccountClearClosed(new pd1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_clear.submitted", new UserAccountClearSubmitted(new rd1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("call.initiated", new CallInitiated(new cw0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("call.closed", new CallClosed(new bw0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("legal_links.selected", new LegalLinksSelected(new c31.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_legal.viewed", new UserAccountLegalViewed(new fe1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_settings.viewed", new UserAccountSettingsViewed(new ie1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.submitted", new DeleteMobileNumberSubmitted(new uy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.succeeded", new DeleteMobileNumberSucceeded(new wy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.failed", new DeleteMobileNumberFailed(new py0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.closed", new DeleteMobileNumberClosed(new ny0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.presented", new DeleteMobileNumberPresented(new ry0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("brand_tab.selected", new BrandTabSelected(new ov0.Event(null, null, null, 7, null))), TuplesKt.m122991a("user_account_communications.viewed", new UserAccountCommunicationsViewed(new zd1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("brand_preferences.viewed", new BrandPreferencesViewed(new nv0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("communication_preferences_checkbox.selected", new CommunicationPreferencesCheckboxSelected(new yw0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("communication_preferences_checkbox.deselected", new CommunicationPreferencesCheckboxDeselected(new xw0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("one_key.selected", new OneKeySelected(new k41.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("account_support.selected", new AccountSupportSelected(new gq0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_communications.selected", new UserAccountCommunicationsSelected(new wd1.Event(null, null, null, null, null, 23, null), new Experience(""))), TuplesKt.m122991a("user_account_communications.presented", new UserAccountCommunicationsPresented(new vd1.Event(null, null, null, null, null, 23, null), new vd1.Experience(""))), TuplesKt.m122991a("user_account_communications.closed", new UserAccountCommunicationsClosed(new sd1.Event(null, null, null, null, null, 23, null), new sd1.Experience(""))), TuplesKt.m122991a("user_account_communications.submitted", new UserAccountCommunicationsSubmitted(new xd1.Event(null, null, null, null, null, 23, null), new xd1.Experience(""))), TuplesKt.m122991a("user_account_communications.succeeded", new UserAccountCommunicationsSucceeded(new yd1.Event(null, null, null, null, null, 23, null), new yd1.Experience(""))), TuplesKt.m122991a("user_account_communications.failed", new UserAccountCommunicationsFailed(new td1.Event(null, null, null, null, null, 23, null), new td1.Experience(""))), TuplesKt.m122991a("user_account_profile.viewed", new UserAccountProfileViewed(new ge1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("user_account_help.viewed", new UserAccountHelpViewed(new de1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_edit_email.selected", new ProfileEditEmailSelected(new r81.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_number_not_confirmed.presented", new ProfileNumberNotConfirmedPresented(new l91.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("profile_mobile_number.selected", new ProfileMobileNumberSelected(new k91.Event(null, null, null, null, 15, null))));

    /* renamed from: a */
    public static final <T> T m278535a(@NotNull T... options) {
        Intrinsics.checkNotNullParameter(options, "options");
        for (T t14 : options) {
            if (t14 != null) {
                return t14;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Event m278536b(@NotNull UniversalProfileAnalyticEvent universalProfileAnalyticEvent) {
        Intrinsics.checkNotNullParameter(universalProfileAnalyticEvent, "<this>");
        return f366729a.get(universalProfileAnalyticEvent.getEventName());
    }

    /* renamed from: c */
    public static final Event m278537c(@NotNull UniversalProfileCheckboxAnalyticEvent universalProfileCheckboxAnalyticEvent) {
        Intrinsics.checkNotNullParameter(universalProfileCheckboxAnalyticEvent, "<this>");
        return f366729a.get(universalProfileCheckboxAnalyticEvent.getEventName());
    }

    /* renamed from: d */
    public static final Event m278538d(@NotNull UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(universalProfileImpressionAnalyticEvent, "<this>");
        return f366729a.get(universalProfileImpressionAnalyticEvent.getEventName());
    }

    /* renamed from: e */
    public static final Event m278539e(@NotNull UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(universalProfileInteractionAnalyticEvent, "<this>");
        return f366729a.get(universalProfileInteractionAnalyticEvent.getEventName());
    }

    /* renamed from: f */
    public static final Event m278540f(@NotNull UniversalProfilePageViewAnalyticEvent universalProfilePageViewAnalyticEvent) {
        Intrinsics.checkNotNullParameter(universalProfilePageViewAnalyticEvent, "<this>");
        return f366729a.get(universalProfilePageViewAnalyticEvent.getEventName());
    }
}
