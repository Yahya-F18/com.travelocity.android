package p723x0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveableStateRegistry.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a?\u0010\t\u001a\u00020\b2\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0006*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000e8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"", "", "", "", "restoredValues", "Lkotlin/Function1;", "", "canBeSaved", "Lx0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Lx0/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/CharSequence;)Z", "Ln0/u1;", "Ln0/u1;", "d", "()Ln0/u1;", "LocalSaveableStateRegistry", "runtime-saveable_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x0.j */
/* loaded from: classes.dex */
public final class C81232j {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC81230h> f335421a = C53482q.m167590f(a.f335422d);

    /* compiled from: SaveableStateRegistry.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx0/h;", "g", "()Lx0/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.j$a */
    public static final class a extends Lambda implements Function0<InterfaceC81230h> {

        /* renamed from: d */
        public static final a f335422d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC81230h invoke() {
            return null;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC81230h m256824a(Map<String, ? extends List<? extends Object>> map, @NotNull Function1<Object, Boolean> function1) {
        return new C81231i(map, function1);
    }

    /* renamed from: c */
    public static final boolean m256826c(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (!CharsKt.m130183b(charSequence.charAt(i14))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC53500u1<InterfaceC81230h> m256827d() {
        return f335421a;
    }
}
