package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007*\u00028\u0001H$¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n*\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00028\u0002H$¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u0007*\u00028\u0002H$¢\u0006\u0004\b\u000f\u0010\tJ\u0013\u0010\u0010\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u0014*\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0007H$¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00028\u00022\b\b\u0002\u0010\"\u001a\u00020!H$¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u00022\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H$¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u0002H\u0002¢\u0006\u0004\b(\u0010)\u0082\u0001\u0002*+¨\u0006,"}, m122960d2 = {"Lrw3/a;", "Element", "Collection", "Builder", "Lnw3/d;", "<init>", "()V", "", "e", "(Ljava/lang/Object;)I", "", "d", "(Ljava/lang/Object;)Ljava/util/Iterator;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "b", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "k", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;I)V", "Lqw3/e;", "decoder", "previous", PhoneLaunchActivity.TAG, "(Lqw3/e;Ljava/lang/Object;)Ljava/lang/Object;", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", "Lqw3/c;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "h", "(Lqw3/c;ILjava/lang/Object;Z)V", "startIndex", "g", "(Lqw3/c;Ljava/lang/Object;II)V", "j", "(Lqw3/c;Ljava/lang/Object;)I", "Lrw3/w;", "Lrw3/l1;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC66188a<Element, Collection, Builder> implements InterfaceC56343d<Collection> {
    public /* synthetic */ AbstractC66188a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: i */
    public static /* synthetic */ void m207551i(AbstractC66188a abstractC66188a, InterfaceC63333c interfaceC63333c, int i14, Object obj, boolean z14, int i15, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        abstractC66188a.mo207559h(interfaceC63333c, i14, obj, z14);
    }

    /* renamed from: a */
    public abstract Builder mo207552a();

    /* renamed from: b */
    public abstract int mo207553b(Builder builder);

    /* renamed from: c */
    public abstract void mo207554c(Builder builder, int i14);

    @NotNull
    /* renamed from: d */
    public abstract Iterator<Element> mo207555d(Collection collection);

    @Override // nw3.InterfaceC56341c
    public Collection deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return m207557f(decoder, null);
    }

    /* renamed from: e */
    public abstract int mo207556e(Collection collection);

    /* renamed from: f */
    public final Collection m207557f(@NotNull InterfaceC63335e decoder, Collection previous) {
        Builder builderMo207552a;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (previous == null || (builderMo207552a = mo207561k(previous)) == null) {
            builderMo207552a = mo207552a();
        }
        Builder builder = builderMo207552a;
        int iMo207553b = mo207553b(builder);
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(getDescriptor());
        if (!interfaceC63333cMo196933c.mo196938i()) {
            while (true) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(getDescriptor());
                if (iMo196988E == -1) {
                    break;
                }
                m207551i(this, interfaceC63333cMo196933c, iMo207553b + iMo196988E, builder, false, 8, null);
            }
        } else {
            mo207558g(interfaceC63333cMo196933c, builder, iMo207553b, m207560j(interfaceC63333cMo196933c, builder));
        }
        interfaceC63333cMo196933c.mo196932b(getDescriptor());
        return mo207562l(builder);
    }

    /* renamed from: g */
    public abstract void mo207558g(@NotNull InterfaceC63333c decoder, Builder builder, int startIndex, int size);

    /* renamed from: h */
    public abstract void mo207559h(@NotNull InterfaceC63333c decoder, int index, Builder builder, boolean checkIndex);

    /* renamed from: j */
    public final int m207560j(InterfaceC63333c decoder, Builder builder) {
        int iMo196950u = decoder.mo196950u(getDescriptor());
        mo207554c(builder, iMo196950u);
        return iMo196950u;
    }

    /* renamed from: k */
    public abstract Builder mo207561k(Collection collection);

    /* renamed from: l */
    public abstract Collection mo207562l(Builder builder);

    public AbstractC66188a() {
    }
}
