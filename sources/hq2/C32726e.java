package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingErrorType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"", "Lhq2/d;", "b", "(Ljava/util/List;)Lhq2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.e */
/* loaded from: classes2.dex */
public final class C32726e {
    /* renamed from: a */
    public static final EnumC32725d m96958a(@NotNull List<? extends EnumC32725d> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC32725d enumC32725d = (EnumC32725d) next;
            if (enumC32725d == EnumC32725d.f123076f || enumC32725d == EnumC32725d.f123077g || enumC32725d == EnumC32725d.f123078h || enumC32725d == EnumC32725d.f123081k) {
                break;
            }
        }
        return (EnumC32725d) next;
    }

    /* renamed from: b */
    public static final EnumC32725d m96959b(@NotNull List<? extends EnumC32725d> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC32725d enumC32725d = (EnumC32725d) next;
            if (enumC32725d == EnumC32725d.f123074d || enumC32725d == EnumC32725d.f123075e) {
                break;
            }
        }
        return (EnumC32725d) next;
    }

    /* renamed from: c */
    public static final EnumC32725d m96960c(@NotNull List<? extends EnumC32725d> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnumC32725d enumC32725d = (EnumC32725d) next;
            if (enumC32725d == EnumC32725d.f123079i || enumC32725d == EnumC32725d.f123080j) {
                break;
            }
        }
        return (EnumC32725d) next;
    }

    /* renamed from: d */
    public static final EnumC32725d m96961d(@NotNull List<? extends EnumC32725d> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EnumC32725d) next) == EnumC32725d.f123082l) {
                break;
            }
        }
        return (EnumC32725d) next;
    }
}
