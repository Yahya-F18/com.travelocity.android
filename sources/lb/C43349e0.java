package lb;

import android.content.Context;
import android.provider.Settings;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p668vb.C77523a;

/* renamed from: lb.e0 */
/* loaded from: classes12.dex */
public final class C43349e0 extends AbstractC43350f implements InterfaceC43353g0 {

    /* renamed from: b */
    public final Context f173377b;

    public C43349e0(Context context) {
        this.f173377b = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "PersonalSettings", "Collecting signals", new Throwable[0]);
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__locale_hash", new InterfaceC43348e() { // from class: lb.y
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173407a.m136757g();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__country_region", new InterfaceC43348e() { // from class: lb.z
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173408a.m136753c();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__language", new InterfaceC43348e() { // from class: lb.a0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173370a.m136756f();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__timezone_offset", new InterfaceC43348e() { // from class: lb.b0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return Integer.valueOf(this.f173372a.m136755e());
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__device_name", new InterfaceC43348e() { // from class: lb.c0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173374a.m136754d();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__screen_brightness", new InterfaceC43348e() { // from class: lb.d0
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return Integer.valueOf(this.f173376a.m136758h());
            }
        });
        return arrayList;
    }

    /* renamed from: c */
    public final String m136753c() {
        return this.f173377b.getResources().getConfiguration().locale.getCountry();
    }

    /* renamed from: d */
    public final String m136754d() {
        return AbstractC43350f.m136759a(Settings.Global.getString(this.f173377b.getContentResolver(), "device_name"));
    }

    /* renamed from: e */
    public final int m136755e() {
        return TimeZone.getDefault().getOffset(new Date().getTime()) / 60000;
    }

    /* renamed from: f */
    public final String m136756f() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: g */
    public final String m136757g() {
        return AbstractC43350f.m136759a(Arrays.asList(this.f173377b.getAssets().getLocales()).toString());
    }

    /* renamed from: h */
    public final int m136758h() {
        return (Settings.System.getInt(this.f173377b.getContentResolver(), "screen_brightness", -1) * 100) / SuggestionResultType.REGION;
    }
}
