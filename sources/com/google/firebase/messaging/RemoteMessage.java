package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.C19347d;
import java.util.Map;

@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new C19379q0();

    /* renamed from: d */
    @SafeParcelable.Field(m49763id = 2)
    public Bundle f63894d;

    /* renamed from: e */
    public Map<String, String> f63895e;

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(m49764id = 2) Bundle bundle) {
        this.f63894d = bundle;
    }

    @KeepForSdk
    /* renamed from: b */
    public Intent m53394b() {
        Intent intent = new Intent();
        intent.putExtras(this.f63894d);
        return intent;
    }

    @NonNull
    public Map<String, String> getData() {
        if (this.f63895e == null) {
            this.f63895e = C19347d.a.m53460a(this.f63894d);
        }
        return this.f63895e;
    }

    public String getMessageId() {
        String string = this.f63894d.getString("google.message_id");
        return string == null ? this.f63894d.getString("message_id") : string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        C19379q0.m53597c(this, parcel, i14);
    }
}
