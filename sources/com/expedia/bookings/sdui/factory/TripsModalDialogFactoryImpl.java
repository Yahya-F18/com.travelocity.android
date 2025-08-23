package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expedia.bookings.data.sdui.trips.SDUITripsDialogButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonLayout;
import com.expedia.bookings.data.sdui.trips.SDUITripsModalDialog;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t23.EGHorizontalContainerViewModel;

/* compiled from: TripsModalDialogFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsModalDialogFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsModalDialogFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;", "tripsEmbeddedContentListFactory", "Lcom/expedia/bookings/sdui/factory/TripsDialogButtonFactory;", "buttonFactory", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;Lcom/expedia/bookings/sdui/factory/TripsDialogButtonFactory;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", OTUXParamsKeys.OT_UX_BUTTONS, "Lj23/d$g0;", "inlineButtonsContainer", "(Ljava/util/List;)Lj23/d$g0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "dialog", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;", "Lcom/expedia/bookings/sdui/factory/TripsDialogButtonFactory;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsModalDialogFactoryImpl implements TripsModalDialogFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsDialogButtonFactory buttonFactory;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    /* compiled from: TripsModalDialogFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUITripsDialogButtonLayout.values().length];
            try {
                iArr[SDUITripsDialogButtonLayout.INLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsModalDialogFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory, @NotNull TripsDialogButtonFactory buttonFactory, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentListFactory, "tripsEmbeddedContentListFactory");
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.typographyFactory = typographyFactory;
        this.tripsEmbeddedContentListFactory = tripsEmbeddedContentListFactory;
        this.buttonFactory = buttonFactory;
        this.fetchResources = fetchResources;
    }

    private final AbstractC36062d.HorizontalContainer inlineButtonsContainer(List<SDUITripsDialogButton> buttons) {
        List<SDUITripsDialogButton> list = buttons;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.buttonFactory.create((SDUITripsDialogButton) it.next()));
        }
        return new AbstractC36062d.HorizontalContainer(new EGHorizontalContainerViewModel(arrayList, new SpaceDecoration(this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, 0, 0, 0, 0, 170, null), true, null, 8, null));
    }

    @Override // com.expedia.bookings.sdui.factory.TripsModalDialogFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsModalDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ArrayList arrayList = new ArrayList();
        String heading = dialog.getHeading();
        if (heading != null) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading, EnumC6044a.f31683r, null, null, null, null, null, 124, null));
        }
        List<SDUITripsContent.TripsEmbeddedContentList> content = dialog.getContent();
        if (content != null) {
            Iterator<T> it = content.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, this.tripsEmbeddedContentListFactory.create((SDUITripsContent.TripsEmbeddedContentList) it.next()));
            }
        }
        List<SDUITripsDialogButton> buttons = dialog.getButtons();
        List<SDUITripsDialogButton> list = buttons;
        if (list != null && !list.isEmpty()) {
            if (WhenMappings.$EnumSwitchMapping$0[dialog.getButtonLayout().ordinal()] == 1) {
                arrayList.add(inlineButtonsContainer(buttons));
                return arrayList;
            }
            Iterator<T> it4 = buttons.iterator();
            while (it4.hasNext()) {
                arrayList.add(this.buttonFactory.create((SDUITripsDialogButton) it4.next()));
            }
        }
        return arrayList;
    }
}
