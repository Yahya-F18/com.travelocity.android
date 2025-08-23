package com.salesforce.marketingcloud.messages.iam;

import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.media.C20194o;
import java.util.Date;

/* renamed from: com.salesforce.marketingcloud.messages.iam.k */
/* loaded from: classes11.dex */
class C20237k implements Parcelable {
    public static final Parcelable.Creator<C20237k> CREATOR = new a();

    /* renamed from: g */
    private static final String f69134g = C20144g.m57918a("MessageHandler");

    /* renamed from: a */
    private final InAppMessage f69135a;

    /* renamed from: b */
    private InterfaceC20235i f69136b;

    /* renamed from: c */
    private long f69137c;

    /* renamed from: d */
    private long f69138d;

    /* renamed from: e */
    private long f69139e;

    /* renamed from: f */
    private boolean f69140f;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.k$a */
    public class a implements Parcelable.Creator<C20237k> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20237k createFromParcel(Parcel parcel) {
            return new C20237k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20237k[] newArray(int i14) {
            return new C20237k[i14];
        }
    }

    public C20237k(Parcel parcel) {
        this((InAppMessage) parcel.readParcelable(InAppMessage.class.getClassLoader()));
        this.f69137c = parcel.readLong();
        this.f69138d = parcel.readLong();
        this.f69140f = parcel.readInt() == 1;
    }

    /* renamed from: h */
    private void m58490h() {
        if (this.f69140f) {
            this.f69138d += SystemClock.elapsedRealtime() - this.f69139e;
        }
    }

    /* renamed from: a */
    public boolean m58493a() {
        InterfaceC20235i interfaceC20235i;
        InAppMessage inAppMessage = this.f69135a;
        return (inAppMessage == null || (interfaceC20235i = this.f69136b) == null || !interfaceC20235i.canDisplay(inAppMessage)) ? false : true;
    }

    /* renamed from: b */
    public long m58494b() {
        return this.f69138d;
    }

    /* renamed from: c */
    public Date m58495c() {
        return new Date(this.f69137c);
    }

    /* renamed from: d */
    public InAppMessage m58496d() {
        return this.f69135a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public C20194o m58497e() {
        InterfaceC20235i interfaceC20235i = this.f69136b;
        if (interfaceC20235i != null) {
            return interfaceC20235i.imageHandler();
        }
        return null;
    }

    /* renamed from: f */
    public void m58498f() {
        m58490h();
    }

    /* renamed from: g */
    public void m58499g() {
        if (this.f69137c == -1) {
            this.f69137c = System.currentTimeMillis();
        }
        this.f69139e = SystemClock.elapsedRealtime();
    }

    /* renamed from: i */
    public int m58500i() {
        InterfaceC20235i interfaceC20235i = this.f69136b;
        if (interfaceC20235i != null) {
            return interfaceC20235i.getStatusBarColor();
        }
        return 0;
    }

    /* renamed from: j */
    public void m58501j() {
        m58490h();
        this.f69140f = false;
    }

    /* renamed from: k */
    public Typeface m58502k() {
        InterfaceC20235i interfaceC20235i = this.f69136b;
        if (interfaceC20235i != null) {
            return interfaceC20235i.getTypeface();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(this.f69135a, i14);
        parcel.writeLong(this.f69137c);
        parcel.writeLong(this.f69138d);
        parcel.writeInt(this.f69140f ? 1 : 0);
    }

    public C20237k(@NonNull InAppMessage inAppMessage) {
        MarketingCloudSdk marketingCloudSdk;
        this.f69137c = -1L;
        this.f69140f = true;
        this.f69135a = inAppMessage;
        if ((MarketingCloudSdk.isInitializing() || MarketingCloudSdk.isReady()) && (marketingCloudSdk = MarketingCloudSdk.getInstance()) != null) {
            this.f69136b = (InterfaceC20235i) marketingCloudSdk.getInAppMessageManager();
        }
    }

    /* renamed from: a */
    public void m58492a(@NonNull C20236j c20236j) {
        InterfaceC20235i interfaceC20235i = this.f69136b;
        if (interfaceC20235i != null) {
            InAppMessage inAppMessage = this.f69135a;
            if (c20236j == null) {
                c20236j = C20236j.m58483e();
            }
            interfaceC20235i.handleMessageFinished(inAppMessage, c20236j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        r2 = r2.f69136b.urlHandler();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.PendingIntent m58491a(@androidx.annotation.NonNull android.content.Context r3, @androidx.annotation.NonNull com.salesforce.marketingcloud.messages.iam.InAppMessage.Button r4) {
        /*
            r2 = this;
            java.lang.String r0 = r4.action()
            com.salesforce.marketingcloud.messages.iam.InAppMessage$Button$ActionType r4 = r4.actionType()
            com.salesforce.marketingcloud.messages.iam.InAppMessage$Button$ActionType r1 = com.salesforce.marketingcloud.messages.iam.InAppMessage.Button.ActionType.url
            if (r4 != r1) goto L31
            if (r0 == 0) goto L31
            com.salesforce.marketingcloud.messages.iam.i r2 = r2.f69136b
            com.salesforce.marketingcloud.UrlHandler r2 = r2.urlHandler()
            if (r2 == 0) goto L31
            java.lang.String r4 = "action"
            android.app.PendingIntent r2 = r2.handleUrl(r3, r0, r4)     // Catch: java.lang.Exception -> L1d
            return r2
        L1d:
            r3 = move-exception
            java.lang.String r4 = com.salesforce.marketingcloud.messages.iam.C20237k.f69134g
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = "Exception thrown by %s while handling url"
            com.salesforce.marketingcloud.C20144g.m57928b(r4, r3, r0, r2)
        L31:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.messages.iam.C20237k.m58491a(android.content.Context, com.salesforce.marketingcloud.messages.iam.InAppMessage$Button):android.app.PendingIntent");
    }
}
