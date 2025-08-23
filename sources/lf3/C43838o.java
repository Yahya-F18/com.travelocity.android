package lf3;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.sponsored_content.C18512R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.C81407g0;

/* compiled from: EGDSTeamSingleMediaItemConfig.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006H\u0000\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b\b\u0010\t\"%\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llf3/p;", "Landroid/content/Context;", "context", "", "e", "(Llf3/p;Landroid/content/Context;)Ljava/lang/String;", "Llf3/d;", "", "g", "(Llf3/d;)Z", "Lx0/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx0/k;", PhoneLaunchActivity.TAG, "()Lx0/k;", "EGDSTeamSubtitleConfigSaver", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.o */
/* loaded from: classes6.dex */
public final class C43838o {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81233k<EGDSTeamSubtitleConfig, Object> f175754a = C81234l.m256829a(new Function2() { // from class: lf3.m
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C43838o.m137710c((InterfaceC81235m) obj, (EGDSTeamSubtitleConfig) obj2);
        }
    }, new Function1() { // from class: lf3.n
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C43838o.m137711d(obj);
        }
    });

    /* renamed from: c */
    public static final Object m137710c(InterfaceC81235m Saver, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
        Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
        if (eGDSTeamSubtitleConfig != null) {
            return C41063f.m123530q(eGDSTeamSubtitleConfig.getLanguageCode(), eGDSTeamSubtitleConfig.getLanguageName(), eGDSTeamSubtitleConfig.getMimeType(), eGDSTeamSubtitleConfig.getUrl());
        }
        return null;
    }

    /* renamed from: d */
    public static final EGDSTeamSubtitleConfig m137711d(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List list = it instanceof List ? (List) it : null;
        if (list == null) {
            return null;
        }
        Object obj = list.get(0);
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(2);
        Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.String");
        Object obj4 = list.get(3);
        Intrinsics.m123813h(obj4, "null cannot be cast to non-null type kotlin.String");
        return new EGDSTeamSubtitleConfig((String) obj, (String) obj2, (String) obj3, (String) obj4);
    }

    @NotNull
    /* renamed from: e */
    public static final String m137712e(EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eGDSTeamSubtitleConfig != null) {
            String str = eGDSTeamSubtitleConfig.getLanguageName() + " (" + C81407g0.m257591b(eGDSTeamSubtitleConfig.getLanguageCode(), C23846d.INSTANCE.m70119a()) + ")";
            if (str != null) {
                return str;
            }
        }
        String string = context.getString(C18512R.string.sponsored_content_subtitle_off_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC81233k<EGDSTeamSubtitleConfig, Object> m137713f() {
        return f175754a;
    }

    /* renamed from: g */
    public static final boolean m137714g(EGDSTeamFileConfig eGDSTeamFileConfig) {
        String url;
        return ((eGDSTeamFileConfig == null || (url = eGDSTeamFileConfig.getUrl()) == null) ? null : HttpUrl.INSTANCE.parse(url)) != null;
    }
}
