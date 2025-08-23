package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.C61512a;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: Tuples.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lrw3/d3;", "A", "B", "C", "Lnw3/d;", "Lkotlin/Triple;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Lnw3/d;Lnw3/d;Lnw3/d;)V", "Lqw3/f;", "encoder", "value", "", PhoneLaunchActivity.TAG, "(Lqw3/f;Lkotlin/Triple;)V", "Lqw3/e;", "decoder", "e", "(Lqw3/e;)Lkotlin/Triple;", "Lqw3/c;", "composite", "b", "(Lqw3/c;)Lkotlin/Triple;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnw3/d;", "Lpw3/f;", "d", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.d3 */
/* loaded from: classes11.dex */
public final class C66207d3<A, B, C> implements InterfaceC56343d<Triple<? extends A, ? extends B, ? extends C>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<A> aSerializer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<B> bSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<C> cSerializer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    public C66207d3(@NotNull InterfaceC56343d<A> aSerializer, @NotNull InterfaceC56343d<B> bSerializer, @NotNull InterfaceC56343d<C> cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        this.aSerializer = aSerializer;
        this.bSerializer = bSerializer;
        this.cSerializer = cSerializer;
        this.descriptor = C61523l.m192131c("kotlin.Triple", new InterfaceC61517f[0], new Function1() { // from class: rw3.c3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66207d3.m207666d(this.f265701d, (C61512a) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m207666d(C66207d3 c66207d3, C61512a buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        C61512a.m192096b(buildClassSerialDescriptor, "first", c66207d3.aSerializer.getDescriptor(), null, false, 12, null);
        C61512a.m192096b(buildClassSerialDescriptor, "second", c66207d3.bSerializer.getDescriptor(), null, false, 12, null);
        C61512a.m192096b(buildClassSerialDescriptor, "third", c66207d3.cSerializer.getDescriptor(), null, false, 12, null);
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final Triple<A, B, C> m207667b(InterfaceC63333c composite) {
        Object objM196992c = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
        Object objM196992c2 = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
        Object objM196992c3 = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
        composite.mo196932b(getDescriptor());
        return new Triple<>(objM196992c, objM196992c2, objM196992c3);
    }

    /* renamed from: c */
    public final Triple<A, B, C> m207668c(InterfaceC63333c composite) {
        Object objM196992c = C66212e3.f265718a;
        Object objM196992c2 = C66212e3.f265718a;
        Object objM196992c3 = C66212e3.f265718a;
        while (true) {
            int iMo196988E = composite.mo196988E(getDescriptor());
            if (iMo196988E == -1) {
                composite.mo196932b(getDescriptor());
                if (objM196992c == C66212e3.f265718a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objM196992c2 == C66212e3.f265718a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objM196992c3 != C66212e3.f265718a) {
                    return new Triple<>(objM196992c, objM196992c2, objM196992c3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iMo196988E == 0) {
                objM196992c = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
            } else if (iMo196988E == 1) {
                objM196992c2 = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
            } else {
                if (iMo196988E != 2) {
                    throw new SerializationException("Unexpected index " + iMo196988E);
                }
                objM196992c3 = InterfaceC63333c.a.m196992c(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
            }
        }
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Triple<A, B, C> deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(getDescriptor());
        return interfaceC63333cMo196933c.mo196938i() ? m207667b(interfaceC63333cMo196933c) : m207668c(interfaceC63333cMo196933c);
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull Triple<? extends A, ? extends B, ? extends C> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(getDescriptor());
        interfaceC63334dMo196965c.mo196976o(getDescriptor(), 0, this.aSerializer, value.m122988d());
        interfaceC63334dMo196965c.mo196976o(getDescriptor(), 1, this.bSerializer, value.m122989e());
        interfaceC63334dMo196965c.mo196976o(getDescriptor(), 2, this.cSerializer, value.m122990f());
        interfaceC63334dMo196965c.mo196964b(getDescriptor());
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return this.descriptor;
    }
}
