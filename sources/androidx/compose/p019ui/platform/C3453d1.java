package androidx.compose.p019ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.C42775x;
import p724x1.SpanStyle;

/* compiled from: AndroidClipboardManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u0016H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010\u0013J\u0015\u0010(\u001a\u00020'H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010\u0018J\u0011\u0010+\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010\u0013R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00061"}, m122960d2 = {"Landroidx/compose/ui/platform/d1;", "", "", "string", "<init>", "(Ljava/lang/String;)V", "Lx1/e0;", "k", "()Lx1/e0;", "Landroidx/compose/ui/graphics/Color;", "d", "()J", "Ll2/v;", "o", "Lc2/d0;", "h", "()Lc2/d0;", "Lc2/y;", PhoneLaunchActivity.TAG, "()I", "Lc2/z;", "g", "Li2/a;", "b", "()F", "Li2/o;", "n", "()Li2/o;", "Li2/k;", "m", "()Li2/k;", "Landroidx/compose/ui/graphics/d2;", "j", "()Landroidx/compose/ui/graphics/d2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()B", "", "i", "Lkotlin/ULong;", "p", "", "e", "l", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.d1 */
/* loaded from: classes.dex */
public final class C3453d1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Parcel parcel;

    public C3453d1(@NotNull String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.parcel = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    /* renamed from: a */
    public final int m14970a() {
        return this.parcel.dataAvail();
    }

    /* renamed from: b */
    public final float m14971b() {
        return C33510a.m99413d(m14974e());
    }

    /* renamed from: c */
    public final byte m14972c() {
        return this.parcel.readByte();
    }

    /* renamed from: d */
    public final long m14973d() {
        return Color.m13117k(m14985p());
    }

    /* renamed from: e */
    public final float m14974e() {
        return this.parcel.readFloat();
    }

    /* renamed from: f */
    public final int m14975f() {
        byte bM14972c = m14972c();
        return bM14972c == 0 ? C7423y.INSTANCE.m31194b() : bM14972c == 1 ? C7423y.INSTANCE.m31193a() : C7423y.INSTANCE.m31194b();
    }

    /* renamed from: g */
    public final int m14976g() {
        byte bM14972c = m14972c();
        return bM14972c == 0 ? C7424z.INSTANCE.m31209b() : bM14972c == 1 ? C7424z.INSTANCE.m31208a() : bM14972c == 3 ? C7424z.INSTANCE.m31210c() : bM14972c == 2 ? C7424z.INSTANCE.m31211d() : C7424z.INSTANCE.m31209b();
    }

    @NotNull
    /* renamed from: h */
    public final FontWeight m14977h() {
        return new FontWeight(m14978i());
    }

    /* renamed from: i */
    public final int m14978i() {
        return this.parcel.readInt();
    }

    /* renamed from: j */
    public final Shadow m14979j() {
        return new Shadow(m14973d(), C21062h.m61909a(m14974e(), m14974e()), m14974e(), null);
    }

    @NotNull
    /* renamed from: k */
    public final SpanStyle m14980k() {
        C3551y1 c3551y1 = new C3551y1(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.parcel.dataAvail() > 1) {
            byte bM14972c = m14972c();
            if (bM14972c != 1) {
                if (bM14972c != 2) {
                    if (bM14972c != 3) {
                        if (bM14972c != 4) {
                            if (bM14972c != 5) {
                                if (bM14972c != 6) {
                                    if (bM14972c != 7) {
                                        if (bM14972c != 8) {
                                            if (bM14972c != 9) {
                                                if (bM14972c != 10) {
                                                    if (bM14972c != 11) {
                                                        if (bM14972c == 12) {
                                                            if (m14970a() < 20) {
                                                                break;
                                                            }
                                                            c3551y1.m15381j(m14979j());
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        if (m14970a() < 4) {
                                                            break;
                                                        }
                                                        c3551y1.m15382k(m14982m());
                                                    }
                                                } else {
                                                    if (m14970a() < 8) {
                                                        break;
                                                    }
                                                    c3551y1.m15372a(m14973d());
                                                }
                                            } else {
                                                if (m14970a() < 8) {
                                                    break;
                                                }
                                                c3551y1.m15383l(m14983n());
                                            }
                                        } else {
                                            if (m14970a() < 4) {
                                                break;
                                            }
                                            c3551y1.m15373b(C33510a.m99412c(m14971b()));
                                        }
                                    } else {
                                        if (m14970a() < 5) {
                                            break;
                                        }
                                        c3551y1.m15380i(m14984o());
                                    }
                                } else {
                                    c3551y1.m15375d(m14981l());
                                }
                            } else {
                                if (m14970a() < 1) {
                                    break;
                                }
                                c3551y1.m15378g(C7424z.m31199e(m14976g()));
                            }
                        } else {
                            if (m14970a() < 1) {
                                break;
                            }
                            c3551y1.m15377f(C7423y.m31186c(m14975f()));
                        }
                    } else {
                        if (m14970a() < 4) {
                            break;
                        }
                        c3551y1.m15379h(m14977h());
                    }
                } else {
                    if (m14970a() < 5) {
                        break;
                    }
                    c3551y1.m15376e(m14984o());
                }
            } else {
                if (m14970a() < 8) {
                    break;
                }
                c3551y1.m15374c(m14973d());
            }
        }
        return c3551y1.m15384m();
    }

    /* renamed from: l */
    public final String m14981l() {
        return this.parcel.readString();
    }

    /* renamed from: m */
    public final C33520k m14982m() {
        int iM14978i = m14978i();
        C33520k.Companion companion = C33520k.INSTANCE;
        boolean z14 = (companion.m99539b().getMask() & iM14978i) != 0;
        boolean z15 = (iM14978i & companion.m99541d().getMask()) != 0;
        return (z14 && z15) ? companion.m99538a(C41063f.m123530q(companion.m99539b(), companion.m99541d())) : z14 ? companion.m99539b() : z15 ? companion.m99541d() : companion.m99540c();
    }

    /* renamed from: n */
    public final TextGeometricTransform m14983n() {
        return new TextGeometricTransform(m14974e(), m14974e());
    }

    /* renamed from: o */
    public final long m14984o() {
        byte bM14972c = m14972c();
        long jM134891b = bM14972c == 1 ? C42775x.INSTANCE.m134891b() : bM14972c == 2 ? C42775x.INSTANCE.m134890a() : C42775x.INSTANCE.m134892c();
        return C42775x.m134886g(jM134891b, C42775x.INSTANCE.m134892c()) ? C42773v.INSTANCE.m134870a() : C42774w.m134871a(m14974e(), jM134891b);
    }

    /* renamed from: p */
    public final long m14985p() {
        return ULong.m123039b(this.parcel.readLong());
    }
}
