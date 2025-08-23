package eb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.C39095n0;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import s30.TripsButtonFields;
import s30.TripsDialogButton;
import s30.TripsDialogButtonAction;
import s30.TripsEmbeddedContentItem;
import s30.TripsEmbeddedContentLineItem;
import s30.TripsEmbeddedContentList;
import s30.TripsModalDialog;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ls30/mf;", "Leb2/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/mf;)Leb2/k0;", "Ls30/s8;", "Leb2/a0;", PhoneLaunchActivity.TAG, "(Ls30/s8;)Leb2/a0;", "Ls30/r9;", "Leb2/d0;", "e", "(Ls30/r9;)Leb2/d0;", "Ls30/e3;", "Leb2/w;", "d", "(Ls30/e3;)Leb2/w;", "Ls30/o9;", "Leb2/c0;", "b", "(Ls30/o9;)Leb2/c0;", "Ls30/k9;", "Leb2/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/k9;)Leb2/b0;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Leb2/i0;", "g", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Leb2/i0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.h */
/* loaded from: classes19.dex */
public final class C24443h {
    /* renamed from: a */
    public static final TripsEmbeddedContentItemVM m72199a(TripsEmbeddedContentItem tripsEmbeddedContentItem) {
        Icon icon;
        TripsEmbeddedContentItem.Icon icon2 = tripsEmbeddedContentItem.getIcon();
        return new TripsEmbeddedContentItemVM((icon2 == null || (icon = icon2.getIcon()) == null) ? null : m72205g(icon), tripsEmbeddedContentItem.getPrimary(), null);
    }

    /* renamed from: b */
    public static final TripsEmbeddedContentLineItemVM m72200b(TripsEmbeddedContentLineItem tripsEmbeddedContentLineItem) {
        List<TripsEmbeddedContentLineItem.Item> listM211963a = tripsEmbeddedContentLineItem.m211963a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211963a, 10));
        Iterator<T> it = listM211963a.iterator();
        while (it.hasNext()) {
            arrayList.add(m72199a(((TripsEmbeddedContentLineItem.Item) it.next()).getTripsEmbeddedContentItem()));
        }
        return new TripsEmbeddedContentLineItemVM(arrayList);
    }

    @NotNull
    /* renamed from: c */
    public static final TripsModalDialogVM m72201c(@NotNull TripsModalDialog tripsModalDialog) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(tripsModalDialog, "<this>");
        EnumC24466x enumC24466xM72282a = EnumC24466x.INSTANCE.m72282a(tripsModalDialog.getButtonLayout().getRawValue());
        List<TripsModalDialog.Button> listM211833b = tripsModalDialog.m211833b();
        ArrayList arrayList2 = null;
        if (listM211833b != null) {
            List<TripsModalDialog.Button> list = listM211833b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m72204f(((TripsModalDialog.Button) it.next()).getTripsDialogButton()));
            }
        } else {
            arrayList = null;
        }
        List<TripsModalDialog.Content> listM211834c = tripsModalDialog.m211834c();
        if (listM211834c != null) {
            List<TripsModalDialog.Content> list2 = listM211834c;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m72203e(((TripsModalDialog.Content) it4.next()).getTripsEmbeddedContentList()));
            }
        }
        return new TripsModalDialogVM(enumC24466xM72282a, arrayList, arrayList2, tripsModalDialog.getHeading());
    }

    /* renamed from: d */
    public static final TripsButtonFieldsVM m72202d(TripsButtonFields tripsButtonFields) {
        String label;
        TripsIconVM tripsIconVMM72205g;
        Icon icon;
        TripsButtonFields.Accessibility accessibility = tripsButtonFields.getAccessibility();
        if (accessibility != null) {
            label = accessibility.getLabel();
            tripsIconVMM72205g = null;
        } else {
            label = null;
            tripsIconVMM72205g = null;
        }
        boolean disabled = tripsButtonFields.getDisabled();
        TripsButtonFields.Icon icon2 = tripsButtonFields.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            tripsIconVMM72205g = m72205g(icon);
        }
        return new TripsButtonFieldsVM(label, disabled, tripsIconVMM72205g, tripsButtonFields.getPrimary(), C39095n0.m116773b(tripsButtonFields.getWidth()));
    }

    /* renamed from: e */
    public static final TripsEmbeddedContentListVM m72203e(TripsEmbeddedContentList tripsEmbeddedContentList) {
        ArrayList arrayList;
        List<TripsEmbeddedContentList.Item> listM212284a = tripsEmbeddedContentList.m212284a();
        if (listM212284a != null) {
            List<TripsEmbeddedContentList.Item> list = listM212284a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m72200b(((TripsEmbeddedContentList.Item) it.next()).getTripsEmbeddedContentLineItem()));
            }
        } else {
            arrayList = null;
        }
        return new TripsEmbeddedContentListVM(arrayList, tripsEmbeddedContentList.getPrimary(), tripsEmbeddedContentList.m212286c(), EnumC24467y.INSTANCE.m72285a(tripsEmbeddedContentList.getTheme().getRawValue()));
    }

    /* renamed from: f */
    public static final TripsDialogButtonVM m72204f(TripsDialogButton tripsDialogButton) {
        TripsDialogButtonAction tripsDialogButtonAction;
        TripsDialogButton.Action action = tripsDialogButton.getAction();
        return new TripsDialogButtonVM((action == null || (tripsDialogButtonAction = action.getTripsDialogButtonAction()) == null) ? null : C24468z.f87113a.m72286a(tripsDialogButtonAction), m72202d(tripsDialogButton.getTripsButtonFields()));
    }

    /* renamed from: g */
    public static final TripsIconVM m72205g(Icon icon) {
        String id4 = icon.getId();
        String description = icon.getDescription();
        uh1 size = icon.getSize();
        EnumC24440f0 enumC24440f0M72195a = size != null ? EnumC24440f0.INSTANCE.m72195a(size.getRawValue()) : null;
        String token = icon.getToken();
        wh1 theme = icon.getTheme();
        EnumC24444h0 enumC24444h0M72208a = theme != null ? EnumC24444h0.INSTANCE.m72208a(theme.getRawValue()) : null;
        String title = icon.getTitle();
        vh1 spotLight = icon.getSpotLight();
        return new TripsIconVM(id4, description, enumC24440f0M72195a, token, enumC24444h0M72208a, title, spotLight != null ? EnumC24442g0.INSTANCE.m72198a(spotLight.getRawValue()) : null);
    }
}
