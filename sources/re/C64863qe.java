package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.EnumC51792yt;
import nd0.C54683t3;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingToolbarFragment;

/* compiled from: BookingServicingToolbarFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/qe;", "Lma/a;", "Lre/pe;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/pe;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/pe;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qe */
/* loaded from: classes13.dex */
public final class C64863qe implements InterfaceC46460a<BookingServicingToolbarFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64863qe f259438a = new C64863qe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "dialog", "navigation");

    /* renamed from: c */
    public static final int f259440c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingToolbarFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC51792yt enumC51792yt = null;
        String strFromJson = null;
        String strFromJson2 = null;
        BookingServicingToolbarFragment.Dialog dialog = null;
        BookingServicingToolbarFragment.Navigation navigation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC51792yt = (EnumC51792yt) C46463b.m146338b(C54683t3.f217083a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                dialog = (BookingServicingToolbarFragment.Dialog) C46463b.m146338b(C46463b.m146339c(C64907re.f259665a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                navigation = (BookingServicingToolbarFragment.Navigation) C46463b.m146339c(C64947se.f259843a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (navigation != null) {
            return new BookingServicingToolbarFragment(enumC51792yt, strFromJson, strFromJson2, dialog, navigation);
        }
        C46471f.m146418a(reader, "navigation");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingToolbarFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C46463b.m146338b(C54683t3.f217083a).toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        c46496r0.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C64907re.f259665a, true)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("navigation");
        C46463b.m146339c(C64947se.f259843a, true).toJson(writer, customScalarAdapters, value.getNavigation());
    }
}
