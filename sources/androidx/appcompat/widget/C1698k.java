package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p423m3.C46023c1;
import p423m3.C46025d;

/* compiled from: AppCompatReceiveContentHelper.java */
/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
public final class C1698k {

    /* compiled from: AppCompatReceiveContentHelper.java */
    /* renamed from: androidx.appcompat.widget.k$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m5740a(@NonNull DragEvent dragEvent, @NonNull TextView textView, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C46023c1.m145001d0(textView, new C46025d.a(dragEvent.getClipData(), 3).m145157a());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th4) {
                textView.endBatchEdit();
                throw th4;
            }
        }

        /* renamed from: b */
        public static boolean m5741b(@NonNull DragEvent dragEvent, @NonNull View view, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C46023c1.m145001d0(view, new C46025d.a(dragEvent.getClipData(), 3).m145157a());
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m5737a(@NonNull View view, @NonNull DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && C46023c1.m144959C(view) != null) {
            Activity activityM5739c = m5739c(view);
            if (activityM5739c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m5740a(dragEvent, (TextView) view, activityM5739c) : a.m5741b(dragEvent, view, activityM5739c);
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m5738b(@NonNull TextView textView, int i14) {
        if (Build.VERSION.SDK_INT >= 31 || C46023c1.m144959C(textView) == null || !(i14 == 16908322 || i14 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C46023c1.m145001d0(textView, new C46025d.a(primaryClip, 1).m145159c(i14 != 16908322 ? 1 : 0).m145157a());
        }
        return true;
    }

    /* renamed from: c */
    public static Activity m5739c(@NonNull View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
