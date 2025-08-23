package fq1;

import android.content.res.Resources;
import androidx.compose.p019ui.C3067R;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import n20.AppGrowthSheetQuery;
import nr1.AnalyticsStreamEvent;
import org.jetbrains.annotations.NotNull;
import p20.AppGrowthSheetActions;
import p20.AppGrowthSheetAnalytics;
import p20.AppGrowthSheetBody;
import p20.AppGrowthSheetContent;
import p20.AppGrowthSheetFooter;
import p20.AppGrowthSheetHeader;
import p20.AppGrowthSheetHeaderMedia;
import p20.EgdsAppGrowthSheet;
import p607t1.C71330i;
import p813zj.ImageWithDimensions;
import p813zj.ShareMedia;
import p813zj.Video;
import s20.SocialShareButtonFragment;
import sq2.C69577i;
import sq2.SocialShareActionArgument;
import sq2.SocialShareData;
import xb3.EnumC82438h;

/* compiled from: AppGrowthSheetQueryExtensions.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u000b\u001a\u00020\n*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001b\u001a\u00020\u001a*\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u001d¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010#\u001a\u0004\u0018\u00010\"*\u00020!¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Ln20/a$c;", "Lsq2/d;", "socialShareActionArgument", "Lfq1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln20/a$c;Lsq2/d;Landroidx/compose/runtime/a;I)Lfq1/d;", "Lp20/c0;", "", "closeAnalyticsPayLoad", "impressionAnalyticsPayload", "Lfq1/f;", "e", "(Lp20/c0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lfq1/f;", "Lp20/a;", "Lfq1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp20/a;Lsq2/d;Landroidx/compose/runtime/a;I)Lfq1/a;", "Lp20/g;", "Lfq1/b;", "b", "(Lp20/g;)Lfq1/b;", "Lp20/r;", "Lfq1/e;", "d", "(Lp20/r;)Lfq1/e;", "Lp20/u;", "Lfq1/g;", PhoneLaunchActivity.TAG, "(Lp20/u;)Lfq1/g;", "Lp20/y;", "Lfq1/h;", "g", "(Lp20/y;)Lfq1/h;", "Lzj/i4;", "Lfq1/j0;", "h", "(Lzj/i4;)Lfq1/j0;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fq1.i0 */
/* loaded from: classes18.dex */
public final class C27850i0 {
    @NotNull
    /* renamed from: a */
    public static final AppGrowthSheetActionsData m83029a(@NotNull AppGrowthSheetActions appGrowthSheetActions, SocialShareActionArgument socialShareActionArgument, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        SocialShareData socialShareDataM217347h;
        SocialShareButtonFragment socialShareButtonFragment;
        SocialShareButtonFragment socialShareButtonFragment2;
        SocialShareButtonFragment socialShareButtonFragment3;
        SocialShareButtonFragment socialShareButtonFragment4;
        Intrinsics.checkNotNullParameter(appGrowthSheetActions, "<this>");
        interfaceC3048a.mo12271u(1511154825);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1511154825, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.toActions (AppGrowthSheetQueryExtensions.kt:87)");
        }
        String str = appGrowthSheetActions.get__typename();
        AppGrowthSheetActions.PrimaryCTA primaryCTA = appGrowthSheetActions.getPrimaryCTA();
        SocialShareButtonFragment.Button button = (primaryCTA == null || (socialShareButtonFragment4 = primaryCTA.getSocialShareButtonFragment()) == null) ? null : socialShareButtonFragment4.getButton();
        interfaceC3048a.mo12271u(-1533946487);
        if (button == null) {
            interfaceC3048a2 = interfaceC3048a;
            socialShareDataM217347h = null;
        } else {
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            AppGrowthSheetActions.PrimaryCTA primaryCTA2 = appGrowthSheetActions.getPrimaryCTA();
            String clickAnalytics = (primaryCTA2 == null || (socialShareButtonFragment2 = primaryCTA2.getSocialShareButtonFragment()) == null) ? null : socialShareButtonFragment2.getClickAnalytics();
            AppGrowthSheetActions.PrimaryCTA primaryCTA3 = appGrowthSheetActions.getPrimaryCTA();
            interfaceC3048a2 = interfaceC3048a;
            socialShareDataM217347h = C69577i.m217347h(button, enumC82438h, socialShareActionArgument, clickAnalytics, (primaryCTA3 == null || (socialShareButtonFragment = primaryCTA3.getSocialShareButtonFragment()) == null) ? null : socialShareButtonFragment.getImpressionAnalytics(), interfaceC3048a2, ((i14 << 3) & 896) | 48, 0);
        }
        interfaceC3048a2.mo12262r();
        AppGrowthSheetActions.SecondaryCTA secondaryCTA = appGrowthSheetActions.getSecondaryCTA();
        SocialShareButtonFragment.Button button2 = (secondaryCTA == null || (socialShareButtonFragment3 = secondaryCTA.getSocialShareButtonFragment()) == null) ? null : socialShareButtonFragment3.getButton();
        AppGrowthSheetActionsData appGrowthSheetActionsData = new AppGrowthSheetActionsData(str, socialShareDataM217347h, button2 != null ? C69577i.m217347h(button2, EnumC82438h.f340254h, null, null, null, interfaceC3048a2, 48, 14) : null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return appGrowthSheetActionsData;
    }

    @NotNull
    /* renamed from: b */
    public static final AppGrowthSheetBodyData m83030b(@NotNull AppGrowthSheetBody appGrowthSheetBody) {
        Intrinsics.checkNotNullParameter(appGrowthSheetBody, "<this>");
        String str = appGrowthSheetBody.get__typename();
        AppGrowthSheetBody.Title title = appGrowthSheetBody.getTitle();
        EgdsStylizedText egdsStylizedText = title != null ? title.getEgdsStylizedText() : null;
        AppGrowthSheetBody.SubTitle subTitle = appGrowthSheetBody.getSubTitle();
        return new AppGrowthSheetBodyData(str, egdsStylizedText, subTitle != null ? subTitle.getEgdsStylizedText() : null, appGrowthSheetBody.getTextList());
    }

    @NotNull
    /* renamed from: c */
    public static final AppGrowthSheetData m83031c(@NotNull AppGrowthSheetQuery.Data data, SocialShareActionArgument socialShareActionArgument, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        AppGrowthSheetGeneralData appGrowthSheetGeneralDataM83033e;
        AppGrowthSheetContent.Header header;
        AppGrowthSheetHeader appGrowthSheetHeader;
        AppGrowthSheetContent.Footer footer;
        AppGrowthSheetFooter appGrowthSheetFooter;
        AppGrowthSheetContent.Body body;
        AppGrowthSheetBody appGrowthSheetBody;
        AppGrowthSheetContent.Actions actions;
        Intrinsics.checkNotNullParameter(data, "<this>");
        interfaceC3048a.mo12271u(115076030);
        if (C3049b.m12463J()) {
            C3049b.m12472S(115076030, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.toAppGrowthSheetData (AppGrowthSheetQueryExtensions.kt:27)");
        }
        AppGrowthSheetQuery.SheetAnalytics sheetAnalytics = data.getAppGrowthSheet().getSheetAnalytics();
        AppGrowthSheetAnalytics appGrowthSheetAnalytics = sheetAnalytics != null ? sheetAnalytics.getAppGrowthSheetAnalytics() : null;
        AppGrowthSheetQuery.SheetContent sheetContent = data.getAppGrowthSheet().getSheetContent();
        AppGrowthSheetContent appGrowthSheetContent = sheetContent != null ? sheetContent.getAppGrowthSheetContent() : null;
        AppGrowthSheetActions appGrowthSheetActions = (appGrowthSheetContent == null || (actions = appGrowthSheetContent.getActions()) == null) ? null : actions.getAppGrowthSheetActions();
        interfaceC3048a.mo12271u(1301904121);
        AppGrowthSheetActionsData appGrowthSheetActionsDataM83029a = appGrowthSheetActions == null ? null : m83029a(appGrowthSheetActions, socialShareActionArgument, interfaceC3048a, i14 & 112);
        interfaceC3048a.mo12262r();
        AppGrowthSheetBodyData appGrowthSheetBodyDataM83030b = (appGrowthSheetContent == null || (body = appGrowthSheetContent.getBody()) == null || (appGrowthSheetBody = body.getAppGrowthSheetBody()) == null) ? null : m83030b(appGrowthSheetBody);
        AppGrowthSheetFooterData appGrowthSheetFooterDataM83032d = (appGrowthSheetContent == null || (footer = appGrowthSheetContent.getFooter()) == null || (appGrowthSheetFooter = footer.getAppGrowthSheetFooter()) == null) ? null : m83032d(appGrowthSheetFooter);
        AppGrowthSheetHeaderData appGrowthSheetHeaderDataM83034f = (appGrowthSheetContent == null || (header = appGrowthSheetContent.getHeader()) == null || (appGrowthSheetHeader = header.getAppGrowthSheetHeader()) == null) ? null : m83034f(appGrowthSheetHeader);
        AppGrowthSheetQuery.Sheet sheet = data.getAppGrowthSheet().getSheet();
        EgdsAppGrowthSheet egdsAppGrowthSheet = sheet != null ? sheet.getEgdsAppGrowthSheet() : null;
        if (egdsAppGrowthSheet == null) {
            appGrowthSheetGeneralDataM83033e = null;
        } else {
            appGrowthSheetGeneralDataM83033e = m83033e(egdsAppGrowthSheet, appGrowthSheetAnalytics != null ? appGrowthSheetAnalytics.getCloseAnalytics() : null, appGrowthSheetAnalytics != null ? appGrowthSheetAnalytics.getImpressionAnalytics() : null, interfaceC3048a, 0);
        }
        AppGrowthSheetData appGrowthSheetData = new AppGrowthSheetData(appGrowthSheetContent != null ? appGrowthSheetContent.get__typename() : null, appGrowthSheetActionsDataM83029a, appGrowthSheetBodyDataM83030b, appGrowthSheetFooterDataM83032d, appGrowthSheetHeaderDataM83034f, appGrowthSheetGeneralDataM83033e);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return appGrowthSheetData;
    }

    /* renamed from: d */
    public static final AppGrowthSheetFooterData m83032d(@NotNull AppGrowthSheetFooter appGrowthSheetFooter) {
        EgdsSpannableText egdsSpannableText;
        Intrinsics.checkNotNullParameter(appGrowthSheetFooter, "<this>");
        AppGrowthSheetFooter.Text text = appGrowthSheetFooter.getText();
        if (text == null || (egdsSpannableText = text.getEgdsSpannableText()) == null) {
            return null;
        }
        return new AppGrowthSheetFooterData(appGrowthSheetFooter.get__typename(), egdsSpannableText);
    }

    @NotNull
    /* renamed from: e */
    public static final AppGrowthSheetGeneralData m83033e(@NotNull EgdsAppGrowthSheet egdsAppGrowthSheet, String str, String str2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Icon icon;
        Icon icon2;
        Icon icon3;
        Icon icon4;
        Icon icon5;
        Icon icon6;
        String description;
        Icon icon7;
        String id4;
        Intrinsics.checkNotNullParameter(egdsAppGrowthSheet, "<this>");
        interfaceC3048a.mo12271u(1611673339);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1611673339, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.toAppGrowthSheetGeneralData (AppGrowthSheetQueryExtensions.kt:53)");
        }
        String str3 = egdsAppGrowthSheet.get__typename();
        List<EgdsAppGrowthSheet.SheetType> listM185676f = egdsAppGrowthSheet.m185676f();
        AnalyticsStreamEvent analyticsStreamEvent = new AnalyticsStreamEvent(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, str);
        AnalyticsStreamEvent analyticsStreamEvent2 = new AnalyticsStreamEvent(MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, str2);
        String str4 = egdsAppGrowthSheet.get__typename();
        String closeText = egdsAppGrowthSheet.getCloseText();
        String closeAccessibility = egdsAppGrowthSheet.getCloseAccessibility();
        ClientSideAnalytics clientSideAnalytics = egdsAppGrowthSheet.getCloseAnalytics().getClientSideAnalytics();
        EgdsAppGrowthSheet.Icon icon8 = egdsAppGrowthSheet.getIcon();
        String str5 = (icon8 == null || (icon7 = icon8.getIcon()) == null || (id4 = icon7.getId()) == null) ? "" : id4;
        EgdsAppGrowthSheet.Icon icon9 = egdsAppGrowthSheet.getIcon();
        String str6 = (icon9 == null || (icon6 = icon9.getIcon()) == null || (description = icon6.getDescription()) == null) ? "" : description;
        EgdsAppGrowthSheet.Icon icon10 = egdsAppGrowthSheet.getIcon();
        vh1 spotLight = null;
        uh1 size = (icon10 == null || (icon5 = icon10.getIcon()) == null) ? null : icon5.getSize();
        EgdsAppGrowthSheet.Icon icon11 = egdsAppGrowthSheet.getIcon();
        String token = (icon11 == null || (icon4 = icon11.getIcon()) == null) ? null : icon4.getToken();
        if (token == null) {
            token = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048a, 0);
        }
        String str7 = token;
        EgdsAppGrowthSheet.Icon icon12 = egdsAppGrowthSheet.getIcon();
        wh1 theme = (icon12 == null || (icon3 = icon12.getIcon()) == null) ? null : icon3.getTheme();
        EgdsAppGrowthSheet.Icon icon13 = egdsAppGrowthSheet.getIcon();
        String title = (icon13 == null || (icon2 = icon13.getIcon()) == null) ? null : icon2.getTitle();
        EgdsAppGrowthSheet.Icon icon14 = egdsAppGrowthSheet.getIcon();
        if (icon14 != null && (icon = icon14.getIcon()) != null) {
            spotLight = icon.getSpotLight();
        }
        AppGrowthSheetGeneralData appGrowthSheetGeneralData = new AppGrowthSheetGeneralData(str3, listM185676f, new AppGrowthSheetButton(str4, closeText, closeAccessibility, clientSideAnalytics, new Icon(str5, str6, size, str7, theme, title, spotLight)), analyticsStreamEvent, analyticsStreamEvent2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return appGrowthSheetGeneralData;
    }

    @NotNull
    /* renamed from: f */
    public static final AppGrowthSheetHeaderData m83034f(@NotNull AppGrowthSheetHeader appGrowthSheetHeader) {
        AppGrowthSheetHeaderMedia appGrowthSheetHeaderMedia;
        Intrinsics.checkNotNullParameter(appGrowthSheetHeader, "<this>");
        String str = appGrowthSheetHeader.get__typename();
        AppGrowthSheetHeader.Badge badge = appGrowthSheetHeader.getBadge();
        AppGrowthSheetHeaderMediaData appGrowthSheetHeaderMediaDataM83035g = null;
        EgdsBadge egdsBadge = badge != null ? badge.getEgdsBadge() : null;
        AppGrowthSheetHeader.Media media = appGrowthSheetHeader.getMedia();
        if (media != null && (appGrowthSheetHeaderMedia = media.getAppGrowthSheetHeaderMedia()) != null) {
            appGrowthSheetHeaderMediaDataM83035g = m83035g(appGrowthSheetHeaderMedia);
        }
        return new AppGrowthSheetHeaderData(str, egdsBadge, appGrowthSheetHeaderMediaDataM83035g);
    }

    @NotNull
    /* renamed from: g */
    public static final AppGrowthSheetHeaderMediaData m83035g(@NotNull AppGrowthSheetHeaderMedia appGrowthSheetHeaderMedia) {
        ShareMedia shareMedia;
        ShareMedia shareMedia2;
        Intrinsics.checkNotNullParameter(appGrowthSheetHeaderMedia, "<this>");
        String str = appGrowthSheetHeaderMedia.get__typename();
        AppGrowthSheetHeaderMedia.DarkModeResource darkModeResource = appGrowthSheetHeaderMedia.getDarkModeResource();
        AppGrowthSheetShareMedia appGrowthSheetShareMediaM83036h = null;
        AppGrowthSheetShareMedia appGrowthSheetShareMediaM83036h2 = (darkModeResource == null || (shareMedia2 = darkModeResource.getShareMedia()) == null) ? null : m83036h(shareMedia2);
        AppGrowthSheetHeaderMedia.DefaultResource defaultResource = appGrowthSheetHeaderMedia.getDefaultResource();
        if (defaultResource != null && (shareMedia = defaultResource.getShareMedia()) != null) {
            appGrowthSheetShareMediaM83036h = m83036h(shareMedia);
        }
        return new AppGrowthSheetHeaderMediaData(str, appGrowthSheetShareMediaM83036h2, appGrowthSheetShareMediaM83036h);
    }

    /* renamed from: h */
    public static final AppGrowthSheetShareMedia m83036h(@NotNull ShareMedia shareMedia) {
        ShareMedia.OnHttpURI onHttpURI;
        HttpURI httpURI;
        ShareMedia.OnVideo onVideo;
        Video video;
        ShareMedia.OnImage onImage;
        ImageWithDimensions imageWithDimensions;
        Intrinsics.checkNotNullParameter(shareMedia, "<this>");
        String str = shareMedia.get__typename();
        int iHashCode = str.hashCode();
        if (iHashCode != -1387680860) {
            if (iHashCode == 82650203) {
                if (!str.equals("Video") || (onVideo = shareMedia.getOnVideo()) == null || (video = onVideo.getVideo()) == null) {
                    return null;
                }
                return new AppGrowthSheetShareMedia(shareMedia.get__typename(), null, null, video, 6, null);
            }
            if (iHashCode == 1012551502 && str.equals("ImageWithDimensions") && (onImage = shareMedia.getOnImage()) != null && (imageWithDimensions = onImage.getImageWithDimensions()) != null) {
                return new AppGrowthSheetShareMedia(shareMedia.get__typename(), imageWithDimensions, null, null, 12, null);
            }
            return null;
        }
        if (str.equals("HttpURI") && (onHttpURI = shareMedia.getOnHttpURI()) != null && (httpURI = onHttpURI.getHttpURI()) != null) {
            return new AppGrowthSheetShareMedia(shareMedia.get__typename(), null, httpURI, null, 10, null);
        }
        return null;
    }
}
