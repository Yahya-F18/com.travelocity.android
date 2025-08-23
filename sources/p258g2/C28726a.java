package p258g2;

import android.text.style.LocaleSpan;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p197e2.LocaleList;
import p227f2.C26271i;

/* compiled from: LocaleExtensions.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lg2/a;", "", "<init>", "()V", "Le2/e;", "localeList", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le2/e;)Ljava/lang/Object;", "Lf2/i;", "textPaint", "", "b", "(Lf2/i;Le2/e;)V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g2.a */
/* loaded from: classes.dex */
public final class C28726a {

    /* renamed from: a */
    @NotNull
    public static final C28726a f106628a = new C28726a();

    @NotNull
    /* renamed from: a */
    public final Object m85630a(@NotNull LocaleList localeList) {
        ArrayList arrayList = new ArrayList(C41064g.m123540y(localeList, 10));
        Iterator<C23846d> it = localeList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPlatformLocale());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new android.os.LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    /* renamed from: b */
    public final void m85631b(@NotNull C26271i textPaint, @NotNull LocaleList localeList) {
        ArrayList arrayList = new ArrayList(C41064g.m123540y(localeList, 10));
        Iterator<C23846d> it = localeList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPlatformLocale());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        textPaint.setTextLocales(new android.os.LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
