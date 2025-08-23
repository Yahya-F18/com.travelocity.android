package p562r3;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import p397l3.C42821d;
import p397l3.C42826i;
import p423m3.C46023c1;
import p423m3.C46025d;

/* compiled from: InputConnectionCompat.java */
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: r3.c */
/* loaded from: classes.dex */
public final class C63607c {

    /* compiled from: InputConnectionCompat.java */
    /* renamed from: r3.c$a */
    public class a extends InputConnectionWrapper {

        /* renamed from: a */
        public final /* synthetic */ b f253795a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputConnection inputConnection, boolean z14, b bVar) {
            super(inputConnection, z14);
            this.f253795a = bVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i14, Bundle bundle) {
            if (this.f253795a.mo9197a(C63608d.m198055f(inputContentInfo), i14, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i14, bundle);
        }
    }

    /* compiled from: InputConnectionCompat.java */
    /* renamed from: r3.c$b */
    public interface b {
        /* renamed from: a */
        boolean mo9197a(@NonNull C63608d c63608d, int i14, Bundle bundle);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m198051a(View view, C63608d c63608d, int i14, Bundle bundle) {
        if ((i14 & 1) != 0) {
            try {
                c63608d.m198059d();
                Parcelable parcelable = (Parcelable) c63608d.m198060e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e14) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e14);
                return false;
            }
        }
        return C46023c1.m145001d0(view, new C46025d.a(new ClipData(c63608d.m198057b(), new ClipData.Item(c63608d.m198056a())), 2).m145160d(c63608d.m198058c()).m145158b(bundle).m145157a()) == null;
    }

    @NonNull
    /* renamed from: b */
    public static b m198052b(@NonNull final View view) {
        C42826i.m135060g(view);
        return new b() { // from class: r3.b
            @Override // p562r3.C63607c.b
            /* renamed from: a */
            public final boolean mo9197a(C63608d c63608d, int i14, Bundle bundle) {
                return C63607c.m198051a(view, c63608d, i14, bundle);
            }
        };
    }

    @NonNull
    /* renamed from: c */
    public static InputConnection m198053c(@NonNull View view, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return m198054d(inputConnection, editorInfo, m198052b(view));
    }

    @NonNull
    @Deprecated
    /* renamed from: d */
    public static InputConnection m198054d(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull b bVar) {
        C42821d.m135048d(inputConnection, "inputConnection must be non-null");
        C42821d.m135048d(editorInfo, "editorInfo must be non-null");
        C42821d.m135048d(bVar, "onCommitContentListener must be non-null");
        return new a(inputConnection, false, bVar);
    }
}
