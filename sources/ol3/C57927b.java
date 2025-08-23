package ol3;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC1561c;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.shape.MaterialShapeDrawable;
import nl3.C55414a;
import p330j.C35847d;
import p423m3.C46023c1;
import vl3.C78027b;

/* compiled from: MaterialAlertDialogBuilder.java */
/* renamed from: ol3.b */
/* loaded from: classes10.dex */
public class C57927b extends DialogInterfaceC1561c.a {
    private static final int DEF_STYLE_ATTR = C18818R.attr.alertDialogStyle;
    private static final int DEF_STYLE_RES = C18818R.style.MaterialAlertDialog_MaterialComponents;
    private static final int MATERIAL_ALERT_DIALOG_THEME_OVERLAY = C18818R.attr.materialAlertDialogTheme;
    private Drawable background;

    @NonNull
    private final Rect backgroundInsets;

    public C57927b(@NonNull Context context) {
        this(context, 0);
    }

    private static Context createMaterialAlertDialogThemedContext(@NonNull Context context) {
        int materialAlertDialogThemeOverlay = getMaterialAlertDialogThemeOverlay(context);
        Context contextM34298c = C8393a.m34298c(context, null, DEF_STYLE_ATTR, DEF_STYLE_RES);
        return materialAlertDialogThemeOverlay == 0 ? contextM34298c : new C35847d(contextM34298c, materialAlertDialogThemeOverlay);
    }

    private static int getMaterialAlertDialogThemeOverlay(@NonNull Context context) {
        TypedValue typedValueM245184a = C78027b.m245184a(context, MATERIAL_ALERT_DIALOG_THEME_OVERLAY);
        if (typedValueM245184a == null) {
            return 0;
        }
        return typedValueM245184a.data;
    }

    private static int getOverridingThemeResId(@NonNull Context context, int i14) {
        return i14 == 0 ? getMaterialAlertDialogThemeOverlay(context) : i14;
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public DialogInterfaceC1561c create() {
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = super.create();
        Window window = dialogInterfaceC1561cCreate.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.background;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).m51284a0(C46023c1.m145034u(decorView));
        }
        window.setBackgroundDrawable(C57928c.m181153b(this.background, this.backgroundInsets));
        decorView.setOnTouchListener(new ViewOnTouchListenerC57926a(dialogInterfaceC1561cCreate, this.backgroundInsets));
        return dialogInterfaceC1561cCreate;
    }

    public Drawable getBackground() {
        return this.background;
    }

    @NonNull
    public C57927b setBackground(Drawable drawable) {
        this.background = drawable;
        return this;
    }

    @NonNull
    public C57927b setBackgroundInsetBottom(int i14) {
        this.backgroundInsets.bottom = i14;
        return this;
    }

    @NonNull
    public C57927b setBackgroundInsetEnd(int i14) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.left = i14;
            return this;
        }
        this.backgroundInsets.right = i14;
        return this;
    }

    @NonNull
    public C57927b setBackgroundInsetStart(int i14) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.right = i14;
            return this;
        }
        this.backgroundInsets.left = i14;
        return this;
    }

    @NonNull
    public C57927b setBackgroundInsetTop(int i14) {
        this.backgroundInsets.top = i14;
        return this;
    }

    public C57927b(@NonNull Context context, int i14) {
        super(createMaterialAlertDialogThemedContext(context), getOverridingThemeResId(context, i14));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i15 = DEF_STYLE_ATTR;
        int i16 = DEF_STYLE_RES;
        this.backgroundInsets = C57928c.m181152a(context2, i15, i16);
        int iM172600c = C55414a.m172600c(context2, C18818R.attr.colorSurface, getClass().getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context2, null, i15, i16);
        materialShapeDrawable.m51275Q(context2);
        materialShapeDrawable.m51285b0(ColorStateList.valueOf(iM172600c));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            materialShapeDrawable.m51282Y(dimension);
        }
        this.background = materialShapeDrawable;
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setAdapter(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setCancelable(boolean z14) {
        return (C57927b) super.setCancelable(z14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, @NonNull String str) {
        return (C57927b) super.setCursor(cursor, onClickListener, str);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setCustomTitle(View view) {
        return (C57927b) super.setCustomTitle(view);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setIconAttribute(int i14) {
        return (C57927b) super.setIconAttribute(i14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNegativeButtonIcon(Drawable drawable) {
        return (C57927b) super.setNegativeButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNeutralButtonIcon(Drawable drawable) {
        return (C57927b) super.setNeutralButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return (C57927b) super.setOnCancelListener(onCancelListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return (C57927b) super.setOnDismissListener(onDismissListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        return (C57927b) super.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        return (C57927b) super.setOnKeyListener(onKeyListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setPositiveButtonIcon(Drawable drawable) {
        return (C57927b) super.setPositiveButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setIcon(int i14) {
        return (C57927b) super.setIcon(i14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setItems(int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setItems(i14, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setMessage(int i14) {
        return (C57927b) super.setMessage(i14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNegativeButton(int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setNegativeButton(i14, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNeutralButton(int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setNeutralButton(i14, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setPositiveButton(int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setPositiveButton(i14, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setTitle(int i14) {
        return (C57927b) super.setTitle(i14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setView(int i14) {
        return (C57927b) super.setView(i14);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setIcon(Drawable drawable) {
        return (C57927b) super.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setItems(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setMessage(CharSequence charSequence) {
        return (C57927b) super.setMessage(charSequence);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setMultiChoiceItems(int i14, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C57927b) super.setMultiChoiceItems(i14, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setNegativeButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setNeutralButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setPositiveButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setTitle(CharSequence charSequence) {
        return (C57927b) super.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setView(View view) {
        return (C57927b) super.setView(view);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C57927b) super.setMultiChoiceItems(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setSingleChoiceItems(int i14, int i15, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setSingleChoiceItems(i14, i15, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setMultiChoiceItems(Cursor cursor, @NonNull String str, @NonNull String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C57927b) super.setMultiChoiceItems(cursor, str, str2, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setSingleChoiceItems(Cursor cursor, int i14, @NonNull String str, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setSingleChoiceItems(cursor, i14, str, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setSingleChoiceItems(CharSequence[] charSequenceArr, int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setSingleChoiceItems(charSequenceArr, i14, onClickListener);
    }

    @Override // androidx.appcompat.app.DialogInterfaceC1561c.a
    @NonNull
    public C57927b setSingleChoiceItems(ListAdapter listAdapter, int i14, DialogInterface.OnClickListener onClickListener) {
        return (C57927b) super.setSingleChoiceItems(listAdapter, i14, onClickListener);
    }
}
