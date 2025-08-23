package com.affirm.android;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardBrand.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m122960d2 = {"Lcom/affirm/android/CardBrand;", "", "type", "", "prefixes", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;)V", "getType", "()Ljava/lang/String;", "Visa", "MasterCard", "Companion", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public enum CardBrand {
    Visa("visa", C41080w.m123628d("4")),
    MasterCard("mastercard", C41081x.m123634j("2221", "2222", "2223", "2224", "2225", "2226", "2227", "2228", "2229", "223", "224", "225", "226", "227", "228", "229", "23", "24", "25", "26", "270", "271", "2720", "50", "51", "52", "53", "54", "55", "67"));


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Set<String> prefixes;

    @NotNull
    private final String type;

    /* compiled from: CardBrand.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/affirm/android/CardBrand$Companion;", "", "()V", "fromCardNumber", "Lcom/affirm/android/CardBrand;", "number", "", "fromCardNumber$affirm_release", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CardBrand fromCardNumber$affirm_release(@NotNull String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            for (CardBrand cardBrand : CardBrand.values()) {
                Set set = cardBrand.prefixes;
                if (set.isEmpty()) {
                    set = null;
                }
                if (set != null) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (C41405k.m130413P(number, (String) it.next(), false, 2, null)) {
                                return cardBrand;
                            }
                        }
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    CardBrand(String str, Set set) {
        this.type = str;
        this.prefixes = set;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    /* synthetic */ CardBrand(String str, Set set, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C41081x.m123629e() : set);
    }
}
