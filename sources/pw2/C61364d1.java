package pw2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import da0.TripsUIItineraryActionButton;
import io.ably.lib.transport.Defaults;
import java.util.NoSuchElementException;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import re.UiGraphicFragment;
import s90.SharedUIAndroid_TripItineraryQuery;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import t50.TripsUIToast;
import u90.DeleteItineraryNote;
import u90.RefreshItineraryItem;
import u90.RemoveItineraryItem;
import u90.TripsUIBookableItineraryItemCard;
import u90.TripsUIDeleteNoteDialog;
import u90.TripsUIDeleteNoteDialogSubmitButton;
import u90.TripsUIItemCardMenuItemEditNote;
import u90.TripsUIItineraryFailureResponse;
import u90.TripsUIItineraryItem;
import u90.TripsUIItineraryLoadingResponse;
import u90.TripsUIItinerarySuccessResponse;
import w90.SharedUIAndroid_TripsRefreshItineraryItemMutation;
import w90.SharedUIAndroid_TripsRemoveItineraryItemMutation;
import x50.TripsUIMenuItem;

/* compiled from: TripItineraryFragmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010\"\u0015\u0010\u0018\u001a\u00020\u0015*\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0015*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001f\u001a\u00020\u000e*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0015*\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010\u001f\u001a\u00020\u000e*\u00020 8F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0015*\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0015\u0010\u001f\u001a\u00020\u000e*\u00020%8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0015\u0010.\u001a\u00020+*\u00020*8F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0015\u00101\u001a\u00020\u000e*\u00020*8F¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u000e*\u00020*8F¢\u0006\u0006\u001a\u0004\b2\u00100\"\u0017\u00108\u001a\u0004\u0018\u000105*\u0002048F¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0017\u00108\u001a\u0004\u0018\u000105*\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0015*\u00020<8F¢\u0006\u0006\u001a\u0004\b=\u0010>\"\u0015\u0010\u001f\u001a\u00020\u000e*\u00020<8F¢\u0006\u0006\u001a\u0004\b?\u0010@\"\u0015\u0010D\u001a\u00020\u000e*\u00020A8F¢\u0006\u0006\u001a\u0004\bB\u0010C\"\u0017\u0010H\u001a\u0004\u0018\u00010E*\u00020<8F¢\u0006\u0006\u001a\u0004\bF\u0010G\"\u0017\u0010L\u001a\u0004\u0018\u00010I*\u00020<8F¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u0017\u0010Q\u001a\u0004\u0018\u00010N*\u00020M8F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, m122960d2 = {"Ls90/a$b;", "Lu90/q4;", "r", "(Ls90/a$b;)Lu90/q4;", "tripItineraryFailureResponse", "Lu90/c6;", "t", "(Ls90/a$b;)Lu90/c6;", "tripItinerarySuccessResponse", "Lu90/h5;", "s", "(Ls90/a$b;)Lu90/h5;", "tripItineraryLoadingResponse", "Lu90/q4$d;", "", "j", "(Lu90/q4$d;)Ljava/lang/String;", "primary", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lu90/x4;", "Lre/kx;", "i", "(Lu90/x4;)Lre/kx;", "iconFragment", "Lu90/j;", PhoneLaunchActivity.TAG, "(Lu90/j;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "m", "(Lu90/j;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lu90/o;", "g", "(Lu90/o;)Lre/kx;", "n", "(Lu90/o;)Ljava/lang/String;", "Lu90/x0;", "h", "(Lu90/x0;)Lre/kx;", "o", "(Lu90/x0;)Ljava/lang/String;", "Lu90/w$e;", "", "w", "(Lu90/w$e;)Z", "isSelected", "k", "(Lu90/w$e;)Ljava/lang/String;", "selectedContentDescription", Defaults.ABLY_VERSION_PARAM, "unselectedContentDescription", "Lw90/d$d;", "Lt50/r4;", "p", "(Lw90/d$d;)Lt50/r4;", "toastResponse", "Lw90/e$d;", "q", "(Lw90/e$d;)Lt50/r4;", "Lu90/a;", "e", "(Lu90/a;)Lre/kx;", "l", "(Lu90/a;)Ljava/lang/String;", "Lu90/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lu90/a$b;)Ljava/lang/String;", "content", "Lu90/j0;", "d", "(Lu90/a;)Lu90/j0;", "deleteNoteDialogSubmitButton", "Lt50/h1;", "u", "(Lu90/a;)Lt50/h1;", "tripsUICloseDialogButton", "Lda0/a;", "Lk50/c;", "b", "(Lda0/a;)Lk50/c;", "clickstreamAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.d1 */
/* loaded from: classes2.dex */
public final class C61364d1 {
    /* renamed from: a */
    public static final String m191737a(TripsUIItineraryFailureResponse.RetryButton retryButton) {
        TripsUIItineraryFailureResponse.Button button;
        TripsUIButton tripsUIButton;
        if (retryButton == null || (button = retryButton.getButton()) == null || (tripsUIButton = button.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getAccessibility();
    }

    /* renamed from: b */
    public static final TripsUIClickstreamAnalytics m191738b(@NotNull TripsUIItineraryActionButton tripsUIItineraryActionButton) {
        Intrinsics.checkNotNullParameter(tripsUIItineraryActionButton, "<this>");
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUIItineraryActionButton.getButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final String m191739c(@NotNull DeleteItineraryNote.Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        return CollectionsKt.m123302E0(dialog.getTripsUIDeleteNoteDialog().m235519a(), " ", null, null, 0, null, null, 62, null);
    }

    /* renamed from: d */
    public static final TripsUIDeleteNoteDialogSubmitButton m191740d(@NotNull DeleteItineraryNote deleteItineraryNote) {
        Intrinsics.checkNotNullParameter(deleteItineraryNote, "<this>");
        for (TripsUIDeleteNoteDialog.FooterButton footerButton : deleteItineraryNote.getDialog().getTripsUIDeleteNoteDialog().m235521c()) {
            if (footerButton.getDeleteNoteDialogFooterButton().getTripsUIDeleteNoteDialogSubmitButton() != null) {
                return footerButton.getDeleteNoteDialogFooterButton().getTripsUIDeleteNoteDialogSubmitButton();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: e */
    public static final IconFragment m191741e(@NotNull DeleteItineraryNote deleteItineraryNote) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(deleteItineraryNote, "<this>");
        TripsUIMenuItem.Graphic graphic = deleteItineraryNote.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: f */
    public static final IconFragment m191742f(@NotNull RefreshItineraryItem refreshItineraryItem) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(refreshItineraryItem, "<this>");
        TripsUIMenuItem.Graphic graphic = refreshItineraryItem.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: g */
    public static final IconFragment m191743g(@NotNull RemoveItineraryItem removeItineraryItem) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(removeItineraryItem, "<this>");
        TripsUIMenuItem.Graphic graphic = removeItineraryItem.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: h */
    public static final IconFragment m191744h(@NotNull TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(tripsUIItemCardMenuItemEditNote, "<this>");
        TripsUIMenuItem.Graphic graphic = tripsUIItemCardMenuItemEditNote.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    @NotNull
    /* renamed from: i */
    public static final IconFragment m191745i(@NotNull TripsUIItineraryItem tripsUIItineraryItem) {
        Intrinsics.checkNotNullParameter(tripsUIItineraryItem, "<this>");
        return tripsUIItineraryItem.getIcon().getIconFragment();
    }

    /* renamed from: j */
    public static final String m191746j(TripsUIItineraryFailureResponse.RetryButton retryButton) {
        TripsUIItineraryFailureResponse.Button button;
        TripsUIButton tripsUIButton;
        if (retryButton == null || (button = retryButton.getButton()) == null || (tripsUIButton = button.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getPrimary();
    }

    @NotNull
    /* renamed from: k */
    public static final String m191747k(@NotNull TripsUIBookableItineraryItemCard.SaveToggle saveToggle) {
        Intrinsics.checkNotNullParameter(saveToggle, "<this>");
        return saveToggle.getTripsUIItineraryItemSaveToggle().getToggle().getTripsUIFavoriteToggle().getSelectedAccessibilityLabel();
    }

    @NotNull
    /* renamed from: l */
    public static final String m191748l(@NotNull DeleteItineraryNote deleteItineraryNote) {
        Intrinsics.checkNotNullParameter(deleteItineraryNote, "<this>");
        return deleteItineraryNote.getItem().getTripsUIMenuItem().getTitle();
    }

    @NotNull
    /* renamed from: m */
    public static final String m191749m(@NotNull RefreshItineraryItem refreshItineraryItem) {
        Intrinsics.checkNotNullParameter(refreshItineraryItem, "<this>");
        return refreshItineraryItem.getItem().getTripsUIMenuItem().getTitle();
    }

    @NotNull
    /* renamed from: n */
    public static final String m191750n(@NotNull RemoveItineraryItem removeItineraryItem) {
        Intrinsics.checkNotNullParameter(removeItineraryItem, "<this>");
        return removeItineraryItem.getItem().getTripsUIMenuItem().getTitle();
    }

    @NotNull
    /* renamed from: o */
    public static final String m191751o(@NotNull TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote) {
        Intrinsics.checkNotNullParameter(tripsUIItemCardMenuItemEditNote, "<this>");
        return tripsUIItemCardMenuItemEditNote.getItem().getTripsUIMenuItem().getTitle();
    }

    /* renamed from: p */
    public static final TripsUIToast m191752p(@NotNull SharedUIAndroid_TripsRefreshItineraryItemMutation.TripsRefreshItineraryItem tripsRefreshItineraryItem) {
        Intrinsics.checkNotNullParameter(tripsRefreshItineraryItem, "<this>");
        SharedUIAndroid_TripsRefreshItineraryItemMutation.Toast toast = tripsRefreshItineraryItem.getToast();
        if (toast != null) {
            return toast.getTripsUIToast();
        }
        return null;
    }

    /* renamed from: q */
    public static final TripsUIToast m191753q(@NotNull SharedUIAndroid_TripsRemoveItineraryItemMutation.TripsRemoveItineraryItem tripsRemoveItineraryItem) {
        Intrinsics.checkNotNullParameter(tripsRemoveItineraryItem, "<this>");
        SharedUIAndroid_TripsRemoveItineraryItemMutation.Toast toast = tripsRemoveItineraryItem.getToast();
        if (toast != null) {
            return toast.getTripsUIToast();
        }
        return null;
    }

    /* renamed from: r */
    public static final TripsUIItineraryFailureResponse m191754r(@NotNull SharedUIAndroid_TripItineraryQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getTripItinerary().getTripsUIItineraryFailureResponse();
    }

    /* renamed from: s */
    public static final TripsUIItineraryLoadingResponse m191755s(@NotNull SharedUIAndroid_TripItineraryQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getTripItinerary().getTripsUIItineraryLoadingResponse();
    }

    /* renamed from: t */
    public static final TripsUIItinerarySuccessResponse m191756t(@NotNull SharedUIAndroid_TripItineraryQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getTripItinerary().getTripsUIItinerarySuccessResponse();
    }

    /* renamed from: u */
    public static final TripsUICloseDialogButton m191757u(@NotNull DeleteItineraryNote deleteItineraryNote) {
        Intrinsics.checkNotNullParameter(deleteItineraryNote, "<this>");
        for (TripsUIDeleteNoteDialog.FooterButton footerButton : deleteItineraryNote.getDialog().getTripsUIDeleteNoteDialog().m235521c()) {
            if (footerButton.getDeleteNoteDialogFooterButton().getTripsUICloseDialogButton() != null) {
                return footerButton.getDeleteNoteDialogFooterButton().getTripsUICloseDialogButton();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: v */
    public static final String m191758v(@NotNull TripsUIBookableItineraryItemCard.SaveToggle saveToggle) {
        Intrinsics.checkNotNullParameter(saveToggle, "<this>");
        return saveToggle.getTripsUIItineraryItemSaveToggle().getToggle().getTripsUIFavoriteToggle().getUnselectedAccessibilityLabel();
    }

    /* renamed from: w */
    public static final boolean m191759w(@NotNull TripsUIBookableItineraryItemCard.SaveToggle saveToggle) {
        Intrinsics.checkNotNullParameter(saveToggle, "<this>");
        return saveToggle.getTripsUIItineraryItemSaveToggle().getToggle().getTripsUIFavoriteToggle().getIsSelected();
    }
}
