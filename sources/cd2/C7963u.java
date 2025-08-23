package cd2;

import ac2.C0648c;
import af2.C0804w;
import af2.SummarySection;
import cd2.AbstractC7893e1;
import cd2.AbstractC7937n1;
import ce2.C8024b;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuDataMapper;
import de2.C21695k;
import ed2.LodgingBadgeData;
import fd2.C27010g;
import fe2.C27054b;
import fe2.LodgingPriceSectionData;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import ge3.EnumC29778b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kb2.TripsSaveItemVM;
import ke.ClientSideAnalytics;
import ke.Date;
import ke.HttpURI;
import ke.Image;
import ke.Mark;
import ke.UiToggle;
import ke2.C40280b;
import ke2.LodgingPropertyRatingData;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C41405k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import l10.BooleanValueFragment;
import l10.DateValueFragment;
import l10.NumberValueFragment;
import l10.RangeValueFragment;
import l10.SelectedValueFragment;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SponsoredContentTargetingInput;
import md0.el0;
import md0.vl3;
import md0.wh1;
import md0.wl3;
import mk.LodgingProductCardQuery;
import nd2.C54941a;
import od2.C57371e;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p415lq.UIGraphicFragment;
import p497oy.LodgingCard;
import p497oy.LodgingCardDateSection;
import p497oy.LodgingCardMediaSection;
import p497oy.LodgingGalleryCarousel;
import p497oy.LodgingHeader;
import p497oy.LodgingMediaItem;
import p497oy.LodgingSaveItem;
import p497oy.PropertySearchListingPlaceholder;
import p519pv.LodgingEgdsStandardMessagingCard;
import p519pv.LodgingHeadingFragment;
import p519pv.LodgingSearchResultHeaderMessageFragment;
import p519pv.PropertyListingFlexibleDateSearchCardFragment;
import p519pv.PropertySearchListingsOverfilteredCard;
import p519pv.PropertySearchListingsSoldOutCard;
import p519pv.SearchResultMessagingModule;
import p586rv.NestedListingContainerFragment;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContainerHeaderFragment;
import p654uv.ShoppingSelectableImageCard;
import p714wr.ShoppingLinkFragment;
import pd2.C59938d;
import pd2.InterfaceC59936b;
import qd2.C62271z;
import qd2.MediaSectionData;
import qq1.C62919e0;
import qr1.C62959d;
import qr1.C62963h;
import qz2.C63487b;
import re.EgdsStylizedTextFragment;
import s30.TripsSaveItem;
import s72.C68037m;
import s72.C68038n;
import s72.C68039o;
import sb3.EnumC68177b;
import se2.C68619h;
import tb2.EnumC72060d;
import tb2.LodgingMessagingCardData;
import tb2.LodgingMessagingLinkAction;
import tz2.AbstractC74583o;
import v20.ShoppingBannerFragment;
import ve2.SaveItemData;
import w12.EnumC78671a;
import we2.C79361f;
import z20.SponsoredContentDate;
import z20.SponsoredContentPlacement;
import zd2.C87138b;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f*\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u0011*\u00020\nH\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\u0011*\u00020\"H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020%H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010+\u001a\u0004\u0018\u00010**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010/\u001a\u00020-*\u00020-2\u0006\u0010.\u001a\u00020\u0000¢\u0006\u0004\b/\u00100\u001a7\u00104\u001a\u00020\u0010*\u00020-2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b4\u00105\u001a\u001b\u00107\u001a\u00020\u000e*\u0002062\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b7\u00108\u001a\u0015\u0010;\u001a\u0004\u0018\u00010:*\u000209H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010?\u001a\u00020>*\u00020=H\u0002¢\u0006\u0004\b?\u0010@\u001a\u001d\u0010C\u001a\u00020B*\u00020A2\b\b\u0002\u0010\u0019\u001a\u00020\u0001H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0013\u0010G\u001a\u00020F*\u00020EH\u0002¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010K\u001a\u0004\u0018\u00010J*\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010L\u001a\u0015\u0010N\u001a\u0004\u0018\u00010M*\u00020\nH\u0000¢\u0006\u0004\bN\u0010O\u001a\u0013\u0010Q\u001a\u00020\"*\u00020PH\u0000¢\u0006\u0004\bQ\u0010R\u001a\u0013\u0010T\u001a\u0004\u0018\u00010\n*\u00020S¢\u0006\u0004\bT\u0010U\u001a\u0013\u0010X\u001a\u00020W*\u00020VH\u0002¢\u0006\u0004\bX\u0010Y\u001a\u0013\u0010[\u001a\u00020W*\u00020ZH\u0002¢\u0006\u0004\b[\u0010\\\u001a\u0013\u0010^\u001a\u00020W*\u00020]H\u0002¢\u0006\u0004\b^\u0010_\u001a\u0013\u0010a\u001a\u00020\u000e*\u00020`H\u0000¢\u0006\u0004\ba\u0010b\u001a\u0013\u0010e\u001a\u00020d*\u00020cH\u0000¢\u0006\u0004\be\u0010f\u001a\u0013\u0010i\u001a\u00020h*\u00020gH\u0000¢\u0006\u0004\bi\u0010j\u001a\u0013\u0010m\u001a\u00020l*\u00020kH\u0000¢\u0006\u0004\bm\u0010n\u001a\u0013\u0010p\u001a\u00020o*\u00020dH\u0000¢\u0006\u0004\bp\u0010q\u001a\u0013\u0010t\u001a\u00020s*\u00020rH\u0000¢\u0006\u0004\bt\u0010u\u001a\u001f\u0010y\u001a\b\u0012\u0004\u0012\u00020x0v*\b\u0012\u0004\u0012\u00020w0vH\u0000¢\u0006\u0004\by\u0010z\u001a\u0011\u0010|\u001a\u00020{*\u00020\t¢\u0006\u0004\b|\u0010}\u001a\u0016\u0010\u0080\u0001\u001a\u00020\u007f*\u00020~H\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0017\u0010\u0083\u0001\u001a\u00020\u000e*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0085\u0001"}, m122960d2 = {"Lcd2/k;", "", "g", "(Lcd2/k;)Z", "h", "Lcd2/e3;", "Lmd0/m33;", "L", "(Lcd2/e3;)Lmd0/m33;", "Liv/b$q0;", "", "p", "(Liv/b$q0;)Ljava/lang/String;", "", "Lcd2/n1;", "Lkotlin/Pair;", "Lcd2/n1$a;", "", "e", "(Ljava/util/List;)Lkotlin/Pair;", "Liv/b$f;", "", "cachedListing", "Ltz2/o;", "experimentProvider", "isCars", "C", "(Liv/b$f;Ljava/util/Set;Ltz2/o;Ljava/lang/Boolean;)Ljava/util/List;", "Lv20/s;", "Lcd2/n1$k;", "G", "(Lv20/s;)Lcd2/n1$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/Integer;", "Lcd2/n1$d;", "d", "(Lcd2/n1$d;)I", "Liv/b$z;", "Lcd2/o;", "t", "(Liv/b$z;)Lcd2/o;", "Luv/g;", "Lcd2/n1$o;", "K", "(Luv/g;)Lcd2/n1$o;", "Loy/c1;", "lodgingCard", "i", "(Loy/c1;Lcd2/k;)Loy/c1;", "cachedShortList", "Lmk/a$h;", "lodgingCancellationInfo", "y", "(Loy/c1;Ljava/util/Set;Lmk/a$h;Z)Lcd2/n1$a;", "Loy/hd;", "B", "(Loy/hd;Ltz2/o;)Lcd2/n1;", "Loy/s1;", "Lcd2/h;", "n", "(Loy/s1;)Lcd2/h;", "Lre/fu;", "Lcd2/g;", "m", "(Lre/fu;)Lcd2/g;", "Loy/c1$c;", "Lcd2/a;", "j", "(Loy/c1$c;Z)Lcd2/a;", "Loy/c1$n0;", "Lcd2/i1;", "w", "(Loy/c1$n0;)Lcd2/i1;", "Loy/c1$e0;", "Lcd2/g1;", "u", "(Loy/c1$e0;)Lcd2/g1;", "Lge3/b;", "M", "(Ljava/lang/String;)Lge3/b;", "Lpv/c;", "A", "(Lpv/c;)Lcd2/n1$d;", "Llq/fi;", PhoneLaunchActivity.TAG, "(Llq/fi;)Ljava/lang/String;", "Lpv/c$k;", "Ltb2/c;", "r", "(Lpv/c$k;)Ltb2/c;", "Lpv/c$i;", "q", "(Lpv/c$i;)Ltb2/c;", "Lpv/c$m;", "s", "(Lpv/c$m;)Ltb2/c;", "Lz20/w2;", "x", "(Lz20/w2;)Lcd2/n1;", "Lz20/w2$d;", "Lcd2/c;", "k", "(Lz20/w2$d;)Lcd2/c;", "Lz20/b2;", "Lmd0/fc0;", "l", "(Lz20/b2;)Lmd0/fc0;", "Lmd0/vl3;", "Lmd0/wl3;", "I", "(Lmd0/vl3;)Lmd0/wl3;", "Lmd0/fm3;", "J", "(Lcd2/c;)Lmd0/fm3;", "Ll10/j2;", "Lmd0/ge3;", "H", "(Ll10/j2;)Lmd0/ge3;", "", "Liv/b$h0;", "Lcd2/e1;", "o", "(Ljava/util/List;)Ljava/util/List;", "Lcd2/m1;", "F", "(Liv/b$q0;)Lcd2/m1;", "Liv/b$i;", "Lcd2/l3;", "N", "(Liv/b$i;)Lcd2/l3;", "Lrv/a;", Defaults.ABLY_VERSION_PARAM, "(Lrv/a;)Lcd2/n1;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.u */
/* loaded from: classes19.dex */
public final class C7963u {
    @NotNull
    /* renamed from: A */
    public static final AbstractC7937n1.d m32756A(@NotNull LodgingEgdsStandardMessagingCard lodgingEgdsStandardMessagingCard) {
        LodgingMessagingLinkAction lodgingMessagingLinkAction;
        LodgingEgdsStandardMessagingCard.Button button;
        LodgingEgdsStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton;
        LodgingMessagingLinkAction lodgingMessagingLinkAction2;
        LodgingEgdsStandardMessagingCard.Button button2;
        LodgingEgdsStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton2;
        UIGraphicFragment uIGraphicFragment;
        LodgingEgdsStandardMessagingCard.Link link;
        LodgingEgdsStandardMessagingCard.Link link2;
        Intrinsics.checkNotNullParameter(lodgingEgdsStandardMessagingCard, "<this>");
        List<LodgingEgdsStandardMessagingCard.Link> listM190752h = lodgingEgdsStandardMessagingCard.m190752h();
        if (listM190752h == null || (link2 = (LodgingEgdsStandardMessagingCard.Link) CollectionsKt.m123365x0(listM190752h, 0)) == null || (lodgingMessagingLinkActionM32788s = m32787r(link2)) == null) {
            List<LodgingEgdsStandardMessagingCard.Button> listM190746b = lodgingEgdsStandardMessagingCard.m190746b();
            if (listM190746b == null || (button = (LodgingEgdsStandardMessagingCard.Button) CollectionsKt.m123365x0(listM190746b, 0)) == null || (onUIPrimaryButton = button.getOnUIPrimaryButton()) == null) {
                lodgingMessagingLinkAction = null;
            } else {
                LodgingMessagingLinkAction lodgingMessagingLinkActionM32788s = m32788s(onUIPrimaryButton);
                lodgingMessagingLinkAction = lodgingMessagingLinkActionM32788s;
            }
        } else {
            lodgingMessagingLinkAction = lodgingMessagingLinkActionM32788s;
        }
        List<LodgingEgdsStandardMessagingCard.Link> listM190752h2 = lodgingEgdsStandardMessagingCard.m190752h();
        if (listM190752h2 == null || (link = (LodgingEgdsStandardMessagingCard.Link) CollectionsKt.m123365x0(listM190752h2, 1)) == null || (lodgingMessagingLinkActionM32788s = m32787r(link)) == null) {
            List<LodgingEgdsStandardMessagingCard.Button> listM190746b2 = lodgingEgdsStandardMessagingCard.m190746b();
            if (listM190746b2 == null || (button2 = (LodgingEgdsStandardMessagingCard.Button) CollectionsKt.m123365x0(listM190746b2, 1)) == null || (onUIPrimaryButton2 = button2.getOnUIPrimaryButton()) == null) {
                lodgingMessagingLinkAction2 = null;
            } else {
                LodgingMessagingLinkAction lodgingMessagingLinkActionM32788s2 = m32788s(onUIPrimaryButton2);
                lodgingMessagingLinkAction2 = lodgingMessagingLinkActionM32788s2;
            }
        } else {
            lodgingMessagingLinkAction2 = lodgingMessagingLinkActionM32788s2;
        }
        LodgingEgdsStandardMessagingCard.Dismiss dismiss = lodgingEgdsStandardMessagingCard.getDismiss();
        LodgingMessagingLinkAction lodgingMessagingLinkActionM32786q = dismiss != null ? m32786q(dismiss) : null;
        String egdsElementId = lodgingEgdsStandardMessagingCard.getEgdsElementId();
        String heading = lodgingEgdsStandardMessagingCard.getHeading();
        String message = lodgingEgdsStandardMessagingCard.getMessage();
        LodgingEgdsStandardMessagingCard.CardGraphic cardGraphic = lodgingEgdsStandardMessagingCard.getCardGraphic();
        LodgingEgdsStandardMessagingCard.CardGraphic cardGraphic2 = lodgingEgdsStandardMessagingCard.getCardGraphic();
        String strM32775f = (cardGraphic2 == null || (uIGraphicFragment = cardGraphic2.getUIGraphicFragment()) == null) ? null : m32775f(uIGraphicFragment);
        LodgingEgdsStandardMessagingCard.ImpressionTracking impressionTracking = lodgingEgdsStandardMessagingCard.getImpressionTracking();
        return new AbstractC7937n1.d(new LodgingMessagingCardData(egdsElementId, heading, message, cardGraphic, lodgingMessagingLinkAction, lodgingMessagingLinkAction2, lodgingMessagingLinkActionM32786q, strM32775f, impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null, lodgingEgdsStandardMessagingCard.getThemeProvider(), C68039o.m213527g(lodgingEgdsStandardMessagingCard.getBackground()), lodgingEgdsStandardMessagingCard.m190755k()));
    }

    @NotNull
    /* renamed from: B */
    public static final AbstractC7937n1 m32757B(@NotNull PropertySearchListingPlaceholder propertySearchListingPlaceholder, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(propertySearchListingPlaceholder, "<this>");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return (Intrinsics.m123810e(propertySearchListingPlaceholder.getLoadingComponent(), "exploreCard") && experimentProvider.resolveExperimentAndLog(EnumC78671a.f322561r.getId()).isControl()) ? AbstractC7937n1.f.f40741a : new AbstractC7937n1.i(propertySearchListingPlaceholder);
    }

    @NotNull
    /* renamed from: C */
    public static final List<AbstractC7937n1> m32758C(@NotNull PropertySearchQuery.Data data, @NotNull final Set<String> cachedListing, @NotNull final AbstractC74583o experimentProvider, final Boolean bool) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        Intrinsics.checkNotNullParameter(cachedListing, "cachedListing");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return SequencesKt___SequencesKt.m130131K(SequencesKt___SequencesKt.m130138r(SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(data.getPropertySearch().m106542i()), new Function1() { // from class: cd2.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7963u.m32759D(cachedListing, bool, experimentProvider, (PropertySearchQuery.PropertySearchListing) obj);
            }
        }), new Function1() { // from class: cd2.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C7963u.m32760E((AbstractC7937n1) obj));
            }
        }));
    }

    /* renamed from: D */
    public static final AbstractC7937n1 m32759D(Set set, Boolean bool, AbstractC74583o abstractC74583o, PropertySearchQuery.PropertySearchListing it) {
        ShoppingBannerFragment shoppingBannerFragment;
        PropertyListingFlexibleDateSearchCardFragment propertyListingFlexibleDateSearchCardFragment;
        NestedListingContainerFragment nestedListingContainerFragment;
        PropertySearchListingsSoldOutCard propertySearchListingsSoldOutCard;
        ShoppingListingContainer shoppingListingContainer;
        ShoppingListingContainer shoppingListingContainer2;
        LodgingHeadingFragment lodgingHeadingFragment;
        PropertySearchListingPlaceholder propertySearchListingPlaceholder;
        LodgingEgdsStandardMessagingCard lodgingEgdsStandardMessagingCard;
        SponsoredContentPlacement sponsoredContentPlacement;
        PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard;
        LodgingCard lodgingCard;
        AbstractC7937n1.a aVarM32795z;
        Intrinsics.checkNotNullParameter(it, "it");
        PropertySearchQuery.OnLodgingCard onLodgingCard = it.getOnLodgingCard();
        if (onLodgingCard != null && (lodgingCard = onLodgingCard.getLodgingCard()) != null && (aVarM32795z = m32795z(lodgingCard, set, null, Intrinsics.m123810e(bool, Boolean.TRUE), 2, null)) != null) {
            return aVarM32795z;
        }
        PropertySearchQuery.OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard = it.getOnPropertySearchListingsOverfilteredCard();
        if (onPropertySearchListingsOverfilteredCard != null && (propertySearchListingsOverfilteredCard = onPropertySearchListingsOverfilteredCard.getPropertySearchListingsOverfilteredCard()) != null) {
            return C21695k.m63756e(propertySearchListingsOverfilteredCard);
        }
        PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement = it.getOnSponsoredContentPlacement();
        AbstractC7937n1.k kVarM32762G = null;
        AbstractC7937n1 abstractC7937n1M32793x = (onSponsoredContentPlacement == null || (sponsoredContentPlacement = onSponsoredContentPlacement.getSponsoredContentPlacement()) == null) ? null : m32793x(sponsoredContentPlacement);
        if (abstractC7937n1M32793x != null) {
            return abstractC7937n1M32793x;
        }
        PropertySearchQuery.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = it.getOnEGDSStandardMessagingCard();
        AbstractC7937n1.d dVarM32756A = (onEGDSStandardMessagingCard == null || (lodgingEgdsStandardMessagingCard = onEGDSStandardMessagingCard.getLodgingEgdsStandardMessagingCard()) == null) ? null : m32756A(lodgingEgdsStandardMessagingCard);
        if (dVarM32756A != null) {
            return dVarM32756A;
        }
        PropertySearchQuery.OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholder = it.getOnPropertySearchListingPlaceholder();
        AbstractC7937n1 abstractC7937n1M32757B = (onPropertySearchListingPlaceholder == null || (propertySearchListingPlaceholder = onPropertySearchListingPlaceholder.getPropertySearchListingPlaceholder()) == null) ? null : m32757B(propertySearchListingPlaceholder, abstractC74583o);
        if (abstractC7937n1M32757B != null) {
            return abstractC7937n1M32757B;
        }
        PropertySearchQuery.OnLodgingHeading onLodgingHeading = it.getOnLodgingHeading();
        AbstractC7937n1.c cVarM63755d = (onLodgingHeading == null || (lodgingHeadingFragment = onLodgingHeading.getLodgingHeadingFragment()) == null) ? null : C21695k.m63755d(lodgingHeadingFragment);
        if (cVarM63755d != null) {
            return cVarM63755d;
        }
        PropertySearchQuery.OnShoppingListingContainer onShoppingListingContainer = it.getOnShoppingListingContainer();
        AbstractC7937n1.l lVarM80217a = (onShoppingListingContainer == null || (shoppingListingContainer2 = onShoppingListingContainer.getShoppingListingContainer()) == null) ? null : C27010g.m80217a(shoppingListingContainer2);
        if (lVarM80217a != null) {
            return lVarM80217a;
        }
        PropertySearchQuery.OnShoppingListingContainer onShoppingListingContainer2 = it.getOnShoppingListingContainer();
        AbstractC7937n1.o oVarM32766K = (onShoppingListingContainer2 == null || (shoppingListingContainer = onShoppingListingContainer2.getShoppingListingContainer()) == null) ? null : m32766K(shoppingListingContainer);
        if (oVarM32766K != null) {
            return oVarM32766K;
        }
        PropertySearchQuery.OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCard = it.getOnPropertySearchListingsSoldOutCard();
        AbstractC7937n1.m mVarM250126a = (onPropertySearchListingsSoldOutCard == null || (propertySearchListingsSoldOutCard = onPropertySearchListingsSoldOutCard.getPropertySearchListingsSoldOutCard()) == null) ? null : C79361f.m250126a(propertySearchListingsSoldOutCard);
        if (mVarM250126a != null) {
            return mVarM250126a;
        }
        PropertySearchQuery.OnNestedListingContainer onNestedListingContainer = it.getOnNestedListingContainer();
        AbstractC7937n1 abstractC7937n1M32791v = (onNestedListingContainer == null || (nestedListingContainerFragment = onNestedListingContainer.getNestedListingContainerFragment()) == null) ? null : m32791v(nestedListingContainerFragment);
        if (abstractC7937n1M32791v != null) {
            return abstractC7937n1M32791v;
        }
        PropertySearchQuery.OnFlexibleDateSearchCard onFlexibleDateSearchCard = it.getOnFlexibleDateSearchCard();
        AbstractC7937n1.b bVarM179155a = (onFlexibleDateSearchCard == null || (propertyListingFlexibleDateSearchCardFragment = onFlexibleDateSearchCard.getPropertyListingFlexibleDateSearchCardFragment()) == null) ? null : C57371e.m179155a(propertyListingFlexibleDateSearchCardFragment);
        if (bVarM179155a != null) {
            return bVarM179155a;
        }
        PropertySearchQuery.OnShoppingBanner onShoppingBanner = it.getOnShoppingBanner();
        if (onShoppingBanner != null && (shoppingBannerFragment = onShoppingBanner.getShoppingBannerFragment()) != null) {
            kVarM32762G = m32762G(shoppingBannerFragment);
        }
        return kVarM32762G != null ? kVarM32762G : AbstractC7937n1.f.f40741a;
    }

    /* renamed from: E */
    public static final boolean m32760E(AbstractC7937n1 property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return !(property instanceof AbstractC7937n1.f);
    }

    @NotNull
    /* renamed from: F */
    public static final PropertyResultsSummaryData m32761F(@NotNull PropertySearchQuery.Summary summary) {
        UiToggle uiToggle;
        Intrinsics.checkNotNullParameter(summary, "<this>");
        List<AbstractC7893e1> listM32784o = m32784o(summary.m106605f());
        PropertySearchQuery.PointsToggle pointsToggle = summary.getLoyaltyInfo().getPointsToggle();
        return new PropertyResultsSummaryData(listM32784o, (pointsToggle == null || (uiToggle = pointsToggle.getUiToggle()) == null) ? null : C0648c.m2056d(uiToggle), m32785p(summary), summary.getShoppingJoinListContainer(), summary.m106600a(), summary.m106606g());
    }

    @NotNull
    /* renamed from: G */
    public static final AbstractC7937n1.k m32762G(@NotNull ShoppingBannerFragment shoppingBannerFragment) {
        Intrinsics.checkNotNullParameter(shoppingBannerFragment, "<this>");
        return new AbstractC7937n1.k(shoppingBannerFragment);
    }

    @NotNull
    /* renamed from: H */
    public static final ShoppingSearchCriteriaInput m32763H(@NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
        ArrayList arrayList5 = null;
        if (listM134454a != null) {
            List<ShoppingSearchCriteriaFragment.Boolean> list = listM134454a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BooleanValueFragment booleanValueFragment = ((ShoppingSearchCriteriaFragment.Boolean) it.next()).getBooleanValueFragment();
                arrayList.add(new BooleanValueInput(booleanValueFragment.getId(), booleanValueFragment.getValue()));
            }
        } else {
            arrayList = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Count> listM134455b = shoppingSearchCriteriaFragment.m134455b();
        if (listM134455b != null) {
            List<ShoppingSearchCriteriaFragment.Count> list2 = listM134455b;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                NumberValueFragment numberValueFragment = ((ShoppingSearchCriteriaFragment.Count) it4.next()).getNumberValueFragment();
                arrayList2.add(new NumberValueInput(numberValueFragment.getId(), numberValueFragment.getValue()));
            }
        } else {
            arrayList2 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList2);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Date> listM134456c = shoppingSearchCriteriaFragment.m134456c();
        if (listM134456c != null) {
            List<ShoppingSearchCriteriaFragment.Date> list3 = listM134456c;
            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            for (ShoppingSearchCriteriaFragment.Date date : list3) {
                DateValueFragment dateValueFragment = date.getDateValueFragment();
                Date date2 = date.getDateValueFragment().getValue().getDate();
                arrayList3.add(new DateValueInput(dateValueFragment.getId(), new DateInput(date2.getDay(), date2.getMonth(), date2.getYear())));
            }
        } else {
            arrayList3 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(arrayList3);
        AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Range> listM134457d = shoppingSearchCriteriaFragment.m134457d();
        if (listM134457d != null) {
            List<ShoppingSearchCriteriaFragment.Range> list4 = listM134457d;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it5 = list4.iterator();
            while (it5.hasNext()) {
                RangeValueFragment rangeValueFragment = ((ShoppingSearchCriteriaFragment.Range) it5.next()).getRangeValueFragment();
                arrayList4.add(new RangeValueInput(rangeValueFragment.getId(), rangeValueFragment.getMax(), rangeValueFragment.getMin()));
            }
        } else {
            arrayList4 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c4 = companion4.m146519c(arrayList4);
        AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
        if (listM134458e != null) {
            List<ShoppingSearchCriteriaFragment.Selection> list5 = listM134458e;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it6 = list5.iterator();
            while (it6.hasNext()) {
                SelectedValueFragment selectedValueFragment = ((ShoppingSearchCriteriaFragment.Selection) it6.next()).getSelectedValueFragment();
                arrayList5.add(new SelectedValueInput(selectedValueFragment.getId(), selectedValueFragment.getValue()));
            }
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, companion5.m146519c(arrayList5));
    }

    @NotNull
    /* renamed from: I */
    public static final wl3 m32764I(@NotNull vl3 vl3Var) {
        Intrinsics.checkNotNullParameter(vl3Var, "<this>");
        return wl3.INSTANCE.m161798a(vl3Var.getRawValue());
    }

    @NotNull
    /* renamed from: J */
    public static final SponsoredContentTargetingInput m32765J(@NotNull BrandResultListingLodgingAdTarget brandResultListingLodgingAdTarget) {
        SponsoredContentDate sponsoredContentDate;
        SponsoredContentDate sponsoredContentDate2;
        Intrinsics.checkNotNullParameter(brandResultListingLodgingAdTarget, "<this>");
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(brandResultListingLodgingAdTarget.getAdults());
        SponsoredContentPlacement.DateEnd dateEnd = brandResultListingLodgingAdTarget.getDateEnd();
        AbstractC46506w0.Present present2 = new AbstractC46506w0.Present((dateEnd == null || (sponsoredContentDate2 = dateEnd.getSponsoredContentDate()) == null) ? null : m32781l(sponsoredContentDate2));
        SponsoredContentPlacement.DateStart dateStart = brandResultListingLodgingAdTarget.getDateStart();
        AbstractC46506w0.Present present3 = new AbstractC46506w0.Present((dateStart == null || (sponsoredContentDate = dateStart.getSponsoredContentDate()) == null) ? null : m32781l(sponsoredContentDate));
        AbstractC46506w0.Present present4 = new AbstractC46506w0.Present(brandResultListingLodgingAdTarget.getDestination());
        AbstractC46506w0.Present present5 = new AbstractC46506w0.Present(brandResultListingLodgingAdTarget.getKids());
        vl3 locationResolver = brandResultListingLodgingAdTarget.getLocationResolver();
        return new SponsoredContentTargetingInput(present, null, present2, present3, present4, present5, new AbstractC46506w0.Present(locationResolver != null ? m32764I(locationResolver) : null), null, 130, null);
    }

    /* renamed from: K */
    public static final AbstractC7937n1.o m32766K(@NotNull ShoppingListingContainer shoppingListingContainer) {
        String text;
        ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment;
        EgdsHeading egdsHeading;
        ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment2;
        ShoppingListingContainerHeaderFragment.OnShoppingListingHeader onShoppingListingHeader;
        Intrinsics.checkNotNullParameter(shoppingListingContainer, "<this>");
        ShoppingListingContainer.ContainerHeader containerHeader = shoppingListingContainer.getContainerHeader();
        if (containerHeader == null || (shoppingListingContainerHeaderFragment2 = containerHeader.getShoppingListingContainerHeaderFragment()) == null || (onShoppingListingHeader = shoppingListingContainerHeaderFragment2.getOnShoppingListingHeader()) == null || (text = onShoppingListingHeader.getTitle()) == null) {
            ShoppingListingContainer.ContainerHeader containerHeader2 = shoppingListingContainer.getContainerHeader();
            text = (containerHeader2 == null || (shoppingListingContainerHeaderFragment = containerHeader2.getShoppingListingContainerHeaderFragment()) == null || (egdsHeading = shoppingListingContainerHeaderFragment.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        }
        List<ShoppingListingContainer.Item> listM239723e = shoppingListingContainer.m239723e();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM239723e.iterator();
        while (it.hasNext()) {
            ShoppingSelectableImageCard shoppingSelectableImageCard = ((ShoppingListingContainer.Item) it.next()).getShoppingSelectableImageCard();
            if (shoppingSelectableImageCard != null) {
                arrayList.add(shoppingSelectableImageCard);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new AbstractC7937n1.o(new ThematicSearchCategoryCarouselData(text, arrayList, shoppingListingContainer.getClickstreamAnalytics()));
    }

    @NotNull
    /* renamed from: L */
    public static final PropertyTravelAdTrackingInfoInput m32767L(@NotNull SponsoredAnalytics sponsoredAnalytics) {
        Intrinsics.checkNotNullParameter(sponsoredAnalytics, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(sponsoredAnalytics.getBeaconIssued());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(sponsoredAnalytics.getTestVersionOverride());
        return new PropertyTravelAdTrackingInfoInput(abstractC46506w0M146519c, companion.m146519c(sponsoredAnalytics.getCandidateHmGuid()), companion.m146519c(sponsoredAnalytics.getPosition()), companion.m146519c(sponsoredAnalytics.getRank()), companion.m146519c(sponsoredAnalytics.getSlots()), abstractC46506w0M146519c2, sponsoredAnalytics.getTrackingData());
    }

    /* renamed from: M */
    public static final EnumC29778b m32768M(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode == -1685257564) {
            if (str.equals("highTier")) {
                return EnumC29778b.f111083f;
            }
            return null;
        }
        if (iHashCode == -1029575980) {
            if (str.equals("extraHighTier")) {
                return EnumC29778b.f111082e;
            }
            return null;
        }
        if (iHashCode == -818033385 && str.equals("middleTier")) {
            return EnumC29778b.f111084g;
        }
        return null;
    }

    @NotNull
    /* renamed from: N */
    public static final WelcomeMessageData m32769N(@NotNull PropertySearchQuery.MessagingModule messagingModule) {
        EgdsHeading egdsHeading;
        Intrinsics.checkNotNullParameter(messagingModule, "<this>");
        SearchResultMessagingModule.Header header = messagingModule.getSearchResultMessagingModule().getHeader();
        return new WelcomeMessageData((header == null || (egdsHeading = header.getEgdsHeading()) == null) ? null : egdsHeading.getText());
    }

    /* renamed from: c */
    public static final Integer m32772c(@NotNull String str) {
        List<String> listMo130233c;
        String str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        MatchResult matchResultM130247d = Regex.m130247d(new Regex("attachBanner\\.(\\d+)"), str, 0, 2, null);
        if (matchResultM130247d == null || (listMo130233c = matchResultM130247d.mo130233c()) == null || (str2 = (String) CollectionsKt.m123365x0(listMo130233c, 1)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str2);
    }

    /* renamed from: d */
    public static final int m32773d(@NotNull AbstractC7937n1.d dVar) {
        String value;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        MatchResult matchResultM130247d = Regex.m130247d(new Regex("\\d+"), String.valueOf(dVar.getData().getHeading()), 0, 2, null);
        if (matchResultM130247d == null || (value = matchResultM130247d.getValue()) == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    /* renamed from: e */
    public static final Pair<AbstractC7937n1.a, Integer> m32774e(@NotNull List<AbstractC7937n1> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<AbstractC7937n1> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            AbstractC7937n1 abstractC7937n1 = (AbstractC7937n1) obj;
            if (abstractC7937n1 instanceof AbstractC7937n1.a) {
                return new Pair<>(abstractC7937n1, Integer.valueOf(i14));
            }
            arrayList.add(Unit.f159932a);
            i14 = i15;
        }
        return null;
    }

    /* renamed from: f */
    public static final String m32775f(@NotNull UIGraphicFragment uIGraphicFragment) {
        Mark mark;
        Mark.Url url;
        HttpURI httpURI;
        Icon icon;
        String token;
        Intrinsics.checkNotNullParameter(uIGraphicFragment, "<this>");
        UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
        if (onIcon != null && (icon = onIcon.getIcon()) != null && (token = icon.getToken()) != null) {
            return token;
        }
        UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
        if (onMark != null && (mark = onMark.getMark()) != null && (url = mark.getUrl()) != null && (httpURI = url.getHttpURI()) != null) {
            return httpURI.getValue();
        }
        UIGraphicFragment.OnIllustration onIllustration = uIGraphicFragment.getOnIllustration();
        if (onIllustration != null) {
            return onIllustration.getLink();
        }
        return null;
    }

    /* renamed from: g */
    public static final boolean m32776g(@NotNull LodgingCardData lodgingCardData) {
        Intrinsics.checkNotNullParameter(lodgingCardData, "<this>");
        LodgingBadgeData badge = lodgingCardData.getMediaSection().getBadge();
        return C41405k.m130399B(badge != null ? badge.getTheme() : null, "sponsored", false, 2, null);
    }

    /* renamed from: h */
    public static final boolean m32777h(LodgingCardData lodgingCardData) {
        MediaSectionData mediaSection;
        LodgingBadgeData badge;
        return Intrinsics.m123810e((lodgingCardData == null || (mediaSection = lodgingCardData.getMediaSection()) == null || (badge = mediaSection.getBadge()) == null) ? null : badge.getTheme(), "sponsored");
    }

    @NotNull
    /* renamed from: i */
    public static final LodgingCard m32778i(@NotNull LodgingCard lodgingCard, @NotNull LodgingCardData lodgingCard2) {
        InterfaceC53449i1<Boolean> interfaceC53449i1M116839f;
        TripsSaveItem tripsSaveItemM213079b;
        LodgingSaveItem lodgingSaveItemM184180b;
        Intrinsics.checkNotNullParameter(lodgingCard, "<this>");
        Intrinsics.checkNotNullParameter(lodgingCard2, "lodgingCard");
        LodgingCardMediaSection.SaveItem saveItem = lodgingCard.getMediaSection().getLodgingCardMediaSection().getSaveItem();
        SaveItemData saveItemData = lodgingCard2.getMediaSection().getSaveItemData();
        if (saveItemData != null) {
            boolean initialChecked = saveItemData.getInitialChecked();
            LodgingCardMediaSection.SaveItem saveItem2 = lodgingCard.getMediaSection().getLodgingCardMediaSection().getSaveItem();
            LodgingSaveItem lodgingSaveItem = saveItem2 != null ? saveItem2.getLodgingSaveItem() : null;
            if (lodgingSaveItem != null && (lodgingSaveItemM184180b = LodgingSaveItem.m184180b(lodgingSaveItem, initialChecked, null, null, null, 14, null)) != null) {
                saveItem = LodgingCardMediaSection.SaveItem.m184403b(saveItem2, null, lodgingSaveItemM184180b, 1, null);
            }
        }
        LodgingCardMediaSection.SaveItem saveItem3 = saveItem;
        LodgingCardMediaSection.SaveTripItem saveTripItem = lodgingCard.getMediaSection().getLodgingCardMediaSection().getSaveTripItem();
        TripsSaveItemVM saveTripItem2 = lodgingCard2.getMediaSection().getSaveTripItem();
        if (saveTripItem2 != null && (interfaceC53449i1M116839f = saveTripItem2.m116839f()) != null) {
            boolean zBooleanValue = interfaceC53449i1M116839f.getValue().booleanValue();
            LodgingCardMediaSection.SaveTripItem saveTripItem3 = lodgingCard.getMediaSection().getLodgingCardMediaSection().getSaveTripItem();
            TripsSaveItem tripsSaveItem = saveTripItem3 != null ? saveTripItem3.getTripsSaveItem() : null;
            if (tripsSaveItem != null && (tripsSaveItemM213079b = TripsSaveItem.m213079b(tripsSaveItem, null, !zBooleanValue, null, null, null, null, null, null, null, 509, null)) != null) {
                saveTripItem = LodgingCardMediaSection.SaveTripItem.m184407b(saveTripItem3, null, tripsSaveItemM213079b, 1, null);
            }
        }
        return LodgingCard.m183000b(lodgingCard, null, null, null, null, null, null, null, null, null, null, LodgingCard.MediaSection.m183036b(lodgingCard.getMediaSection(), null, LodgingCardMediaSection.m184384b(lodgingCard.getMediaSection().getLodgingCardMediaSection(), null, null, saveItem3, saveTripItem, null, null, 51, null), 1, null), null, null, null, null, null, null, null, null, null, null, 2096127, null);
    }

    /* renamed from: j */
    public static final AmenityData m32779j(LodgingCard.Amenity amenity, boolean z14) {
        C62959d c62959dM195969j = z14 ? C62963h.m195969j(amenity.getIcon().getIcon(), null, null, 3, null) : C62963h.m195969j(amenity.getIcon().getIcon(), null, null, 1, null);
        String text = amenity.getText();
        wh1 theme = amenity.getIcon().getIcon().getTheme();
        return new AmenityData(text, c62959dM195969j, theme != null ? theme.getRawValue() : null);
    }

    @NotNull
    /* renamed from: k */
    public static final BrandResultListingLodgingAdTarget m32780k(@NotNull SponsoredContentPlacement.Targeting targeting) {
        Intrinsics.checkNotNullParameter(targeting, "<this>");
        return new BrandResultListingLodgingAdTarget(targeting.getAdults(), targeting.getDestination(), targeting.getKids(), targeting.getDateStart(), targeting.getDateEnd(), targeting.getLocationResolver());
    }

    @NotNull
    /* renamed from: l */
    public static final DateInput m32781l(@NotNull SponsoredContentDate sponsoredContentDate) {
        Intrinsics.checkNotNullParameter(sponsoredContentDate, "<this>");
        return new DateInput(sponsoredContentDate.getDay(), sponsoredContentDate.getMonth(), sponsoredContentDate.getYear());
    }

    /* renamed from: m */
    public static final DateMessage m32782m(EgdsStylizedTextFragment egdsStylizedTextFragment) {
        String text = egdsStylizedTextFragment.getText();
        String accessibility = egdsStylizedTextFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = egdsStylizedTextFragment.getText();
        }
        return new DateMessage(text, accessibility, C68038n.m213519a(egdsStylizedTextFragment.getWeight()), C68037m.m213518a(egdsStylizedTextFragment.getTheme()));
    }

    /* renamed from: n */
    public static final FlexDateData m32783n(LodgingCardDateSection lodgingCardDateSection) {
        ArrayList arrayList;
        List<LodgingCardDateSection.Message> listM184081a = lodgingCardDateSection.m184081a();
        if (listM184081a != null) {
            arrayList = new ArrayList();
            Iterator<T> it = listM184081a.iterator();
            while (it.hasNext()) {
                EgdsStylizedTextFragment egdsStylizedTextFragment = ((LodgingCardDateSection.Message) it.next()).getEgdsStylizedTextFragment();
                DateMessage dateMessageM32782m = egdsStylizedTextFragment != null ? m32782m(egdsStylizedTextFragment) : null;
                if (dateMessageM32782m != null) {
                    arrayList.add(dateMessageM32782m);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return new FlexDateData(arrayList);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [cd2.e1$b] */
    /* JADX WARN: Type inference failed for: r2v5, types: [cd2.e1$c] */
    @NotNull
    /* renamed from: o */
    public static final List<AbstractC7893e1> m32784o(@NotNull List<PropertySearchQuery.ResultMessage> list) {
        ShoppingLinkFragment shoppingLinkFragment;
        AbstractC7893e1.a bVar;
        Icon icon;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LodgingSearchResultHeaderMessageFragment lodgingSearchResultHeaderMessageFragment = ((PropertySearchQuery.ResultMessage) it.next()).getLodgingSearchResultHeaderMessageFragment();
            AbstractC7893e1.a aVar = null;
            aVar = null;
            c62959dM195969j = null;
            C62959d c62959dM195969j = null;
            aVar = null;
            aVar = null;
            if (lodgingSearchResultHeaderMessageFragment.getOnEGDSPlainText() != null) {
                LodgingSearchResultHeaderMessageFragment.OnEGDSPlainText onEGDSPlainText = lodgingSearchResultHeaderMessageFragment.getOnEGDSPlainText();
                if (onEGDSPlainText != null) {
                    aVar = new AbstractC7893e1.a(onEGDSPlainText.getText());
                }
            } else {
                if (lodgingSearchResultHeaderMessageFragment.getOnEGDSStandardLink() != null) {
                    LodgingSearchResultHeaderMessageFragment.OnEGDSStandardLink onEGDSStandardLink = lodgingSearchResultHeaderMessageFragment.getOnEGDSStandardLink();
                    if (onEGDSStandardLink != null) {
                        String text = onEGDSStandardLink.getText();
                        String value = onEGDSStandardLink.getAction().getResource().getValue();
                        String accessibility = onEGDSStandardLink.getAction().getAccessibility();
                        UILinkActionData uILinkActionData = new UILinkActionData(value, accessibility != null ? accessibility : "", onEGDSStandardLink.getAction().getAnalytics().getClientSideAnalytics());
                        LodgingSearchResultHeaderMessageFragment.Icon icon2 = onEGDSStandardLink.getIcon();
                        if (icon2 != null && (icon = icon2.getIcon()) != null) {
                            c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
                        }
                        bVar = new AbstractC7893e1.c(new StandardLinkData(text, uILinkActionData, c62959dM195969j));
                        aVar = bVar;
                    }
                } else if (lodgingSearchResultHeaderMessageFragment.getShoppingLinkFragment() != null && (shoppingLinkFragment = lodgingSearchResultHeaderMessageFragment.getShoppingLinkFragment()) != null) {
                    String actionId = shoppingLinkFragment.getActionId();
                    String text2 = shoppingLinkFragment.getText();
                    ShoppingLinkFragment.TrailingIcon trailingIcon = shoppingLinkFragment.getTrailingIcon();
                    String id4 = trailingIcon != null ? trailingIcon.getId() : null;
                    bVar = new AbstractC7893e1.b(new StandardActionData(actionId, text2, id4 != null ? id4 : ""));
                    aVar = bVar;
                }
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final String m32785p(@NotNull PropertySearchQuery.Summary summary) {
        PropertySearchQuery.OnLodgingHeader onLodgingHeader;
        LodgingHeader lodgingHeader;
        Intrinsics.checkNotNullParameter(summary, "<this>");
        PropertySearchQuery.Header header = summary.getHeader();
        if (header == null || (onLodgingHeader = header.getOnLodgingHeader()) == null || (lodgingHeader = onLodgingHeader.getLodgingHeader()) == null) {
            return null;
        }
        return lodgingHeader.getText();
    }

    /* renamed from: q */
    public static final LodgingMessagingLinkAction m32786q(LodgingEgdsStandardMessagingCard.Dismiss dismiss) {
        return new LodgingMessagingLinkAction(dismiss.getLabel(), null, null, dismiss.getAnalytics().getClientSideAnalytics(), dismiss.getAccessibility(), 4, null);
    }

    /* renamed from: r */
    public static final LodgingMessagingLinkAction m32787r(LodgingEgdsStandardMessagingCard.Link link) {
        return new LodgingMessagingLinkAction(link.getText(), link.getAction().getResource().getValue(), null, link.getAction().getAnalytics().getClientSideAnalytics(), link.getText(), 4, null);
    }

    /* renamed from: s */
    public static final LodgingMessagingLinkAction m32788s(LodgingEgdsStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton) {
        String value;
        ClientSideAnalytics clientSideAnalytics;
        LodgingEgdsStandardMessagingCard.OnUILinkAction onUILinkAction;
        LodgingEgdsStandardMessagingCard.Analytics1 analytics;
        LodgingEgdsStandardMessagingCard.OnUILinkAction onUILinkAction2;
        LodgingEgdsStandardMessagingCard.ButtonLinkResource buttonLinkResource;
        String primary = onUIPrimaryButton.getPrimary();
        LodgingEgdsStandardMessagingCard.ButtonAction buttonAction = onUIPrimaryButton.getButtonAction();
        if (buttonAction == null || (onUILinkAction2 = buttonAction.getOnUILinkAction()) == null || (buttonLinkResource = onUILinkAction2.getButtonLinkResource()) == null) {
            value = null;
            clientSideAnalytics = null;
        } else {
            value = buttonLinkResource.getValue();
            clientSideAnalytics = null;
        }
        EnumC72060d enumC72060d = EnumC72060d.f288888e;
        LodgingEgdsStandardMessagingCard.ButtonAction buttonAction2 = onUIPrimaryButton.getButtonAction();
        if (buttonAction2 != null && (onUILinkAction = buttonAction2.getOnUILinkAction()) != null && (analytics = onUILinkAction.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        String accessibility = onUIPrimaryButton.getAccessibility();
        if (accessibility == null) {
            accessibility = onUIPrimaryButton.getPrimary();
        }
        return new LodgingMessagingLinkAction(primary, value, enumC72060d, clientSideAnalytics, accessibility);
    }

    /* renamed from: t */
    public static final LodgingPaginationData m32789t(@NotNull PropertySearchQuery.Pagination pagination) {
        PropertySearchQuery.Analytics analytics;
        Intrinsics.checkNotNullParameter(pagination, "<this>");
        PropertySearchQuery.SubSets subSets = pagination.getSubSets();
        ClientSideAnalytics clientSideAnalytics = null;
        PropertySearchQuery.NextSubSet nextSubSet = subSets != null ? subSets.getNextSubSet() : null;
        PropertySearchQuery.Trigger trigger = pagination.getTrigger();
        PropertySearchQuery.OnLodgingScrollTrigger onLodgingScrollTrigger = trigger != null ? trigger.getOnLodgingScrollTrigger() : null;
        if (nextSubSet == null) {
            return null;
        }
        int size = nextSubSet.getSize();
        int startingIndex = nextSubSet.getStartingIndex();
        Integer triggerAfterPosition = onLodgingScrollTrigger != null ? onLodgingScrollTrigger.getTriggerAfterPosition() : null;
        if (onLodgingScrollTrigger != null && (analytics = onLodgingScrollTrigger.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new LodgingPaginationData(size, startingIndex, triggerAfterPosition, clientSideAnalytics);
    }

    /* renamed from: u */
    public static final MissingFilterData m32790u(LodgingCard.MissingFilters missingFilters) {
        EgdsStylizedText egdsStylizedText;
        if (missingFilters == null || (egdsStylizedText = missingFilters.getEgdsStylizedText()) == null) {
            return null;
        }
        return new MissingFilterData(egdsStylizedText.getText(), C62919e0.m195863j(egdsStylizedText, null, 0, 3, null));
    }

    @NotNull
    /* renamed from: v */
    public static final AbstractC7937n1 m32791v(@NotNull NestedListingContainerFragment nestedListingContainerFragment) {
        Intrinsics.checkNotNullParameter(nestedListingContainerFragment, "<this>");
        return nestedListingContainerFragment.getLayout().getOnEGDSBasicTabs() != null ? C68619h.m214561b(nestedListingContainerFragment) : (nestedListingContainerFragment.getLayout().getOnShoppingListingExpandoCardContainer() == null && nestedListingContainerFragment.getLayout().getOnShoppingBanner() == null) ? AbstractC7937n1.f.f40741a : C8024b.m33035a(nestedListingContainerFragment);
    }

    /* renamed from: w */
    public static final PerkData m32792w(LodgingCard.PerkBadge perkBadge) {
        String text = perkBadge.getText();
        String theme = perkBadge.getTheme();
        return new PerkData(text, theme != null ? m32768M(theme) : null, perkBadge.getAccessibility(), "icon__gift");
    }

    @NotNull
    /* renamed from: x */
    public static final AbstractC7937n1 m32793x(@NotNull SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(sponsoredContentPlacement, "<this>");
        if (!Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "BRAND_RESULT_LISTING_LODGING") && !Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "DESTINATION_EXPERIENCE") && !Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "ALTERNATE_DESTINATIONS_CAROUSEL") && !Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "SPONSORED_PROPERTIES_CAROUSEL") && !Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "MULTI_LISTING_AD") && !Intrinsics.m123810e(sponsoredContentPlacement.getProductType().name(), "BRAND_RESULT_LISTING_CARS")) {
            return AbstractC7937n1.f.f40741a;
        }
        String strName = sponsoredContentPlacement.getProductType().name();
        String sponsoredContentId = sponsoredContentPlacement.getSponsoredContentContext().getSponsoredContentId();
        String variant = sponsoredContentPlacement.getSponsoredContentContext().getVariant();
        String pageName = sponsoredContentPlacement.getSponsoredContentContext().getPageName();
        SponsoredContentPlacement.Targeting targeting = sponsoredContentPlacement.getSponsoredContentContext().getTargeting();
        return new AbstractC7937n1.n(new SponsoredContentLodgingData(strName, sponsoredContentId, variant, pageName, targeting != null ? m32780k(targeting) : null, null, 0, 96, null));
    }

    @NotNull
    /* renamed from: y */
    public static final AbstractC7937n1.a m32794y(@NotNull LodgingCard lodgingCard, @NotNull Set<String> cachedShortList, LodgingProductCardQuery.PropertyCancellationInfo hVar, boolean z14) {
        LodgingCard.Action action;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI;
        List<LodgingCard.StandardBadge> listM183143j;
        LodgingCardDateSection lodgingCardDateSection;
        CardLinkData cardLinkDataM32658a;
        LodgingGalleryCarousel lodgingGalleryCarousel;
        List<LodgingGalleryCarousel.Medium> listM184238f;
        List<LodgingCard.PerkBadge> listM183141h;
        List<LodgingCard.Amenity> listM183134a;
        List<LodgingCard.FeaturedElement> listM183135b;
        List<LodgingCard.FeaturedMessage> listM183136c;
        List<LodgingCard.LocationInfo> listM183138e;
        LodgingCard.Header header;
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI2;
        LodgingCard.Resource1 resource;
        List<LodgingCard.Message> listM183139f;
        LodgingCard.Message message;
        EgdsTextWrapper egdsTextWrapper;
        String text;
        List<LodgingCard.Action> listM183125a;
        Object next;
        Intrinsics.checkNotNullParameter(lodgingCard, "<this>");
        Intrinsics.checkNotNullParameter(cachedShortList, "cachedShortList");
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = lodgingCard.getShoppingJoinListContainer();
        if (shoppingJoinListContainer == null || (listM183125a = shoppingJoinListContainer.m183125a()) == null) {
            action = null;
        } else {
            Iterator<T> it = listM183125a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LodgingCard.Action action2 = (LodgingCard.Action) next;
                if (lodgingCard.getClickActionId() != null) {
                    LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI3 = action2.getOnShoppingNavigateToURI();
                    if (Intrinsics.m123810e(onShoppingNavigateToURI3 != null ? onShoppingNavigateToURI3.getActionId() : null, lodgingCard.getClickActionId())) {
                        break;
                    }
                }
            }
            action = (LodgingCard.Action) next;
        }
        LodgingCard.HeadingSection headingSection = lodgingCard.getHeadingSection();
        if (headingSection == null || (listM183139f = headingSection.m183139f()) == null || (message = (LodgingCard.Message) CollectionsKt.firstOrNull(listM183139f)) == null || (egdsTextWrapper = message.getEgdsTextWrapper()) == null) {
            str = null;
        } else {
            EgdsPlainText egdsPlainText = egdsTextWrapper.getEgdsPlainText();
            if (egdsPlainText == null || (text = egdsPlainText.getText()) == null) {
                EgdsStylizedText egdsStylizedText = egdsTextWrapper.getEgdsStylizedText();
                text = egdsStylizedText != null ? egdsStylizedText.getText() : null;
            }
            str = text;
        }
        String id4 = lodgingCard.getId();
        String value = (action == null || (onShoppingNavigateToURI2 = action.getOnShoppingNavigateToURI()) == null || (resource = onShoppingNavigateToURI2.getResource()) == null) ? null : resource.getValue();
        LodgingCard.CallOut callOut = lodgingCard.getCallOut();
        String text2 = callOut != null ? callOut.getText() : null;
        LodgingCard.CardLink cardLink = lodgingCard.getCardLink();
        CardLinkData cardLinkDataM32658a2 = cardLink != null ? C7943p.m32658a(cardLink) : null;
        LodgingCard.FeaturedHeader featuredHeader = lodgingCard.getFeaturedHeader();
        String text3 = (featuredHeader == null || (header = featuredHeader.getHeader()) == null) ? null : header.getText();
        LodgingCard.HeadingSection headingSection2 = lodgingCard.getHeadingSection();
        String heading = headingSection2 != null ? headingSection2.getHeading() : null;
        LodgingCard.HeadingSection headingSection3 = lodgingCard.getHeadingSection();
        if (headingSection3 == null || (listM183138e = headingSection3.m183138e()) == null) {
            arrayList = null;
        } else {
            List<LodgingCard.LocationInfo> list = listM183138e;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList8.add(C87138b.m273453a((LodgingCard.LocationInfo) it4.next()));
            }
            arrayList = arrayList8;
        }
        LodgingCard.HeadingSection headingSection4 = lodgingCard.getHeadingSection();
        LodgingPropertyRatingData lodgingPropertyRatingDataM121011a = C40280b.m121011a(headingSection4 != null ? headingSection4.getProductRating() : null);
        List<SummarySection> listM2622l = C0804w.m2622l(lodgingCard, hVar);
        MediaSectionData mediaSectionDataM194012d = C62271z.m194012d(lodgingCard.getMediaSection(), cachedShortList);
        LodgingPriceSectionData lodgingPriceSectionDataM80309b = C27054b.m80309b(lodgingCard.getPriceSection());
        List<InterfaceC59936b> listM187296a = C59938d.m187296a(lodgingCard);
        LodgingCard.HeadingSection headingSection5 = lodgingCard.getHeadingSection();
        if (headingSection5 == null || (listM183136c = headingSection5.m183136c()) == null) {
            arrayList2 = null;
        } else {
            List<LodgingCard.FeaturedMessage> list2 = listM183136c;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList9.add(C54941a.m170994c((LodgingCard.FeaturedMessage) it5.next()));
            }
            arrayList2 = arrayList9;
        }
        LodgingCard.HeadingSection headingSection6 = lodgingCard.getHeadingSection();
        if (headingSection6 == null || (listM183135b = headingSection6.m183135b()) == null) {
            arrayList3 = null;
        } else {
            List<LodgingCard.FeaturedElement> list3 = listM183135b;
            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it6 = list3.iterator();
            while (it6.hasNext()) {
                arrayList3.add(C54941a.m170993b((LodgingCard.FeaturedElement) it6.next(), lodgingCard.getShoppingJoinListContainer(), lodgingCard.m183008i()));
            }
        }
        LodgingCard.HeadingSection headingSection7 = lodgingCard.getHeadingSection();
        if (headingSection7 == null || (listM183134a = headingSection7.m183134a()) == null) {
            arrayList4 = null;
        } else {
            List<LodgingCard.Amenity> list4 = listM183134a;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it7 = list4.iterator();
            while (it7.hasNext()) {
                arrayList4.add(m32779j((LodgingCard.Amenity) it7.next(), z14));
            }
        }
        LodgingCard.HeadingSection headingSection8 = lodgingCard.getHeadingSection();
        if (headingSection8 == null || (listM183141h = headingSection8.m183141h()) == null) {
            arrayList5 = null;
        } else {
            List<LodgingCard.PerkBadge> list5 = listM183141h;
            ArrayList arrayList10 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it8 = list5.iterator();
            while (it8.hasNext()) {
                arrayList10.add(m32792w((LodgingCard.PerkBadge) it8.next()));
            }
            arrayList5 = arrayList10;
        }
        LodgingCard.ImpressionAnalytics impressionAnalytics = lodgingCard.getImpressionAnalytics();
        LodgingCard.RenderAnalytics renderAnalytics = lodgingCard.getRenderAnalytics();
        LodgingCard.CompareSection compareSection = lodgingCard.getCompareSection();
        LodgingCardMediaSection.Gallery gallery = lodgingCard.getMediaSection().getLodgingCardMediaSection().getGallery();
        if (gallery == null || (lodgingGalleryCarousel = gallery.getLodgingGalleryCarousel()) == null || (listM184238f = lodgingGalleryCarousel.m184238f()) == null) {
            arrayList6 = null;
        } else {
            ArrayList arrayList11 = new ArrayList();
            Iterator<T> it9 = listM184238f.iterator();
            while (it9.hasNext()) {
                LodgingMediaItem.OnImage onImage = ((LodgingGalleryCarousel.Medium) it9.next()).getLodgingMediaItem().getMedia().getOnImage();
                Image image = onImage != null ? onImage.getImage() : null;
                if (image != null) {
                    arrayList11.add(image);
                }
            }
            arrayList6 = arrayList11;
        }
        LodgingCard.CardLink cardLink2 = lodgingCard.getCardLink();
        SponsoredAnalytics sponsoredAnalyticsM32659b = (cardLink2 == null || (cardLinkDataM32658a = C7943p.m32658a(cardLink2)) == null) ? null : C7943p.m32659b(cardLinkDataM32658a);
        LodgingCard.DateSection dateSection = lodgingCard.getDateSection();
        FlexDateData flexDateDataM32783n = (dateSection == null || (lodgingCardDateSection = dateSection.getLodgingCardDateSection()) == null) ? null : m32783n(lodgingCardDateSection);
        String clickActionId = lodgingCard.getClickActionId();
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer2 = lodgingCard.getShoppingJoinListContainer();
        List<LodgingCard.Content> listM183008i = lodgingCard.m183008i();
        List<LodgingCard.AdaptexSuccessActionTracking> listM183002c = lodgingCard.m183002c();
        LodgingCard.HeadingSection headingSection9 = lodgingCard.getHeadingSection();
        MissingFilterData missingFilterDataM32790u = m32790u(headingSection9 != null ? headingSection9.getMissingFilters() : null);
        LodgingCard.HeadingSection headingSection10 = lodgingCard.getHeadingSection();
        if (headingSection10 == null || (listM183143j = headingSection10.m183143j()) == null) {
            arrayList7 = null;
        } else {
            List<LodgingCard.StandardBadge> list6 = listM183143j;
            ArrayList arrayList12 = new ArrayList(C41064g.m123540y(list6, 10));
            Iterator<T> it10 = list6.iterator();
            while (it10.hasNext()) {
                arrayList12.add(((LodgingCard.StandardBadge) it10.next()).getEgdsStandardBadge());
            }
            arrayList7 = arrayList12;
        }
        LodgingCard.HeadingSection headingSection11 = lodgingCard.getHeadingSection();
        LodgingCard.Analytics2 analytics = (action == null || (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) == null) ? null : onShoppingNavigateToURI.getAnalytics();
        List<LodgingCard.ShoppingInvokeFunctionParam> listM183019t = lodgingCard.m183019t();
        el0 cardBackgroundTheme = lodgingCard.getCardBackgroundTheme();
        EnumC68177b enumC68177b = cardBackgroundTheme != null ? (EnumC68177b) C63487b.m197654a(cardBackgroundTheme, EnumC68177b.class) : null;
        ThreeDotsMenuDataMapper threeDotsMenuDataMapper = ThreeDotsMenuDataMapper.INSTANCE;
        LodgingCard.HeadingSection headingSection12 = lodgingCard.getHeadingSection();
        return new AbstractC7937n1.a(new LodgingCardData(id4, value, text2, cardLinkDataM32658a2, text3, heading, arrayList, lodgingPropertyRatingDataM121011a, listM2622l, mediaSectionDataM194012d, lodgingPriceSectionDataM80309b, listM187296a, arrayList2, arrayList3, arrayList4, arrayList5, impressionAnalytics, renderAnalytics, compareSection, arrayList6, str, sponsoredAnalyticsM32659b, flexDateDataM32783n, clickActionId, shoppingJoinListContainer2, listM183019t, listM183008i, listM183002c, missingFilterDataM32790u, arrayList7, headingSection11, analytics, enumC68177b, threeDotsMenuDataMapper.mapThreeDotsMenu(headingSection12 != null ? headingSection12.m183144k() : null), lodgingCard.m183022w()));
    }

    /* renamed from: z */
    public static /* synthetic */ AbstractC7937n1.a m32795z(LodgingCard lodgingCard, Set set, LodgingProductCardQuery.PropertyCancellationInfo hVar, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            set = C41081x.m123629e();
        }
        if ((i14 & 2) != 0) {
            hVar = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m32794y(lodgingCard, set, hVar, z14);
    }
}
