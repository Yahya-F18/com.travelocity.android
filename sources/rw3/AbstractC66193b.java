package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;
import nw3.C56348i;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: AbstractPolymorphicSerializer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lrw3/b;", "", "T", "Lnw3/d;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", "Lqw3/c;", "", "klassName", "Lnw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqw3/c;Ljava/lang/String;)Lnw3/c;", "Lnw3/q;", "d", "(Lqw3/f;Ljava/lang/Object;)Lnw3/q;", "compositeDecoder", "b", "(Lqw3/c;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "e", "()Lkotlin/reflect/KClass;", "baseClass", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC66193b<T> implements InterfaceC56343d<T> {
    /* renamed from: b */
    public final T m207592b(InterfaceC63333c compositeDecoder) {
        return (T) InterfaceC63333c.a.m196992c(compositeDecoder, getDescriptor(), 1, C56348i.m175555a(this, compositeDecoder, compositeDecoder.mo196948s(getDescriptor(), 0)), null, 8, null);
    }

    /* renamed from: c */
    public InterfaceC56341c<T> mo175563c(@NotNull InterfaceC63333c decoder, String klassName) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.getSerializersModule().mo240488e(mo175554e(), klassName);
    }

    /* renamed from: d */
    public InterfaceC56356q<T> mo175564d(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return encoder.getSerializersModule().mo240489f(mo175554e(), value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nw3.InterfaceC56341c
    @NotNull
    public final T deserialize(@NotNull InterfaceC63335e decoder) {
        T t14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (interfaceC63333cMo196933c.mo196938i()) {
            t14 = (T) m207592b(interfaceC63333cMo196933c);
        } else {
            Object objM196992c = null;
            while (true) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(getDescriptor());
                if (iMo196988E != -1) {
                    if (iMo196988E == 0) {
                        objectRef.f160328d = (T) interfaceC63333cMo196933c.mo196948s(getDescriptor(), iMo196988E);
                    } else {
                        if (iMo196988E != 1) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("Invalid index in polymorphic deserialization of ");
                            String str = (String) objectRef.f160328d;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb4.append(str);
                            sb4.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb4.append(iMo196988E);
                            throw new SerializationException(sb4.toString());
                        }
                        T t15 = objectRef.f160328d;
                        if (t15 == 0) {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                        }
                        objectRef.f160328d = t15;
                        objM196992c = InterfaceC63333c.a.m196992c(interfaceC63333cMo196933c, getDescriptor(), iMo196988E, C56348i.m175555a(this, interfaceC63333cMo196933c, (String) t15), null, 8, null);
                    }
                } else {
                    if (objM196992c == null) {
                        throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.f160328d)).toString());
                    }
                    Intrinsics.m123813h(objM196992c, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                    t14 = (T) objM196992c;
                }
            }
        }
        interfaceC63333cMo196933c.mo196932b(descriptor);
        return t14;
    }

    @NotNull
    /* renamed from: e */
    public abstract KClass<T> mo175554e();

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC56356q<? super T> interfaceC56356qM175556b = C56348i.m175556b(this, encoder, value);
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor);
        interfaceC63334dMo196965c.mo196984w(getDescriptor(), 0, interfaceC56356qM175556b.getDescriptor().getSerialName());
        InterfaceC61517f descriptor2 = getDescriptor();
        Intrinsics.m123813h(interfaceC56356qM175556b, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        interfaceC63334dMo196965c.mo196976o(descriptor2, 1, interfaceC56356qM175556b, value);
        interfaceC63334dMo196965c.mo196964b(descriptor);
    }
}
