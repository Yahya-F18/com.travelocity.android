package p692w4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: CreationExtras.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J,\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lw4/d;", "Lw4/a;", "initialExtras", "<init>", "(Lw4/a;)V", "T", "Lw4/a$b;", Element.JSON_PROPERTY_KEY, "t", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lw4/a$b;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw4/a$b;)Ljava/lang/Object;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w4.d */
/* loaded from: classes.dex */
public final class C78838d extends AbstractC78835a {
    /* JADX WARN: Multi-variable type inference failed */
    public C78838d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p692w4.AbstractC78835a
    /* renamed from: a */
    public <T> T mo247557a(@NotNull AbstractC78835a.b<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) m247558b().get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final <T> void m247561c(@NotNull AbstractC78835a.b<T> key, T t14) {
        Intrinsics.checkNotNullParameter(key, "key");
        m247558b().put(key, t14);
    }

    public C78838d(@NotNull AbstractC78835a initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        m247558b().putAll(initialExtras.m247558b());
    }

    public /* synthetic */ C78838d(AbstractC78835a abstractC78835a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC78835a.a.f323498b : abstractC78835a);
    }
}
