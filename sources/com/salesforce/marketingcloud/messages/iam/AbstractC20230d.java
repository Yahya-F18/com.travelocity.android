package com.salesforce.marketingcloud.messages.iam;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.internal.C20152a;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.media.C20199t;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p423m3.C46023c1;

/* renamed from: com.salesforce.marketingcloud.messages.iam.d */
/* loaded from: classes11.dex */
abstract class AbstractC20230d {

    /* renamed from: a */
    private final View.OnClickListener f69110a;

    /* renamed from: b */
    private final Typeface f69111b;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.d$a */
    public class a implements Comparator<InAppMessage.Button> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InAppMessage.Button button, InAppMessage.Button button2) {
            return button.index() - button2.index();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.d$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f69113a;

        /* renamed from: b */
        final /* synthetic */ int f69114b;

        /* renamed from: c */
        final /* synthetic */ View f69115c;

        public b(View view, int i14, View view2) {
            this.f69113a = view;
            this.f69114b = i14;
            this.f69115c = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            this.f69113a.getHitRect(rect);
            int i14 = rect.top;
            int i15 = this.f69114b;
            rect.top = i14 - i15;
            rect.left -= i15;
            rect.bottom += i15;
            rect.right += i15;
            this.f69115c.setTouchDelegate(new TouchDelegate(rect, this.f69113a));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.d$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f69117a;

        static {
            int[] iArr = new int[InAppMessage.Size.values().length];
            f69117a = iArr;
            try {
                iArr[InAppMessage.Size.f69096l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69117a[InAppMessage.Size.f69097m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69117a[InAppMessage.Size.f69098s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AbstractC20230d(View.OnClickListener onClickListener, Typeface typeface) {
        this.f69110a = onClickListener;
        this.f69111b = typeface;
    }

    /* renamed from: a */
    private void m58454a(ViewGroup viewGroup) {
        Space space = new Space(viewGroup.getContext());
        space.setLayoutParams(new LinearLayout.LayoutParams(Math.round(mo58435b(viewGroup.getResources())), -1));
        viewGroup.addView(space);
    }

    /* renamed from: a */
    public abstract float mo58430a(Resources resources);

    /* renamed from: a */
    public abstract float mo58431a(Resources resources, InAppMessage.Size size);

    /* renamed from: a */
    public abstract int mo58432a();

    /* renamed from: b */
    public abstract float mo58435b(Resources resources);

    /* renamed from: b */
    public abstract float mo58436b(Resources resources, InAppMessage.Size size);

    /* renamed from: b */
    public abstract int mo58437b();

    /* renamed from: b */
    public void mo58438b(@NonNull View view, @NonNull C20237k c20237k) {
    }

    /* renamed from: c */
    public abstract float mo58439c(Resources resources);

    /* renamed from: c */
    public abstract float mo58440c(Resources resources, InAppMessage.Size size);

    /* renamed from: c */
    public abstract int mo58441c();

    /* renamed from: d */
    public abstract int mo58442d();

    /* renamed from: e */
    public abstract int mo58443e();

    /* renamed from: f */
    public abstract int mo58444f();

    /* renamed from: g */
    public abstract int mo58445g();

    /* renamed from: h */
    public abstract int mo58446h();

    /* renamed from: a */
    private void m58453a(View view, InAppMessage.TextField textField) {
        TextView textView = (TextView) view.findViewById(mo58432a());
        if (textView == null) {
            return;
        }
        if (!m58455a(textField)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        Typeface typeface = this.f69111b;
        if (typeface != null) {
            textView.setTypeface(typeface, 0);
        }
        C20233g.m58475a(textView, textField.text(), C20233g.m58472a(view.getContext(), textField.fontColor(), C20059R.color.mcsdk_iam_default_font_color), mo58431a(view.getContext().getResources(), textField.fontSize()), C20233g.m58473a(textField.alignment()));
    }

    /* renamed from: b */
    private void m58459b(ViewGroup viewGroup) {
        Space space = new Space(viewGroup.getContext());
        space.setLayoutParams(new LinearLayout.LayoutParams(-1, Math.round(mo58439c(viewGroup.getResources()))));
        viewGroup.addView(space);
    }

    /* renamed from: a */
    private void m58450a(View view) {
        if (view == null) {
            return;
        }
        View view2 = (View) view.getParent();
        view2.post(new b(view, Math.round(mo58430a(view.getContext().getResources())), view2));
    }

    /* renamed from: b */
    private void m58458b(View view, InAppMessage.TextField textField) {
        TextView textView = (TextView) view.findViewById(mo58446h());
        if (textView == null) {
            return;
        }
        if (!m58455a(textField)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        Typeface typeface = this.f69111b;
        if (typeface != null) {
            textView.setTypeface(typeface, 1);
        }
        C20233g.m58475a(textView, textField.text(), C20233g.m58472a(view.getContext(), textField.fontColor(), C20059R.color.mcsdk_iam_default_font_color), mo58440c(view.getContext().getResources(), textField.fontSize()), C20233g.m58473a(textField.alignment()));
    }

    /* renamed from: a */
    private void m58451a(View view, C20194o c20194o, InAppMessage.Media media, InAppMessage.Type type) {
        ImageView imageView = (ImageView) view.findViewById(mo58443e());
        if (imageView == null) {
            return;
        }
        Context context = view.getContext();
        if (media == null) {
            View viewFindViewById = view.findViewById(mo58442d());
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            } else {
                imageView.setVisibility(8);
                return;
            }
        }
        if (c20194o != null) {
            imageView.setVisibility(0);
            C20199t c20199tM58338d = c20194o.m58299b(media.url()).m58338d();
            if (type == InAppMessage.Type.fullImageFill) {
                c20199tM58338d.m58336b();
            } else {
                c20199tM58338d.m58328a();
            }
            c20199tM58338d.m58329a(m58457b(context, media.cornerRadius()), m58449a(context, media.borderWidth()), C20233g.m58472a(context, media.borderColor(), C20059R.color.mcsdk_iam_default_border)).m58333a(imageView);
        }
    }

    /* renamed from: b */
    private float m58457b(Context context, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        Resources resources = context.getResources();
        int i14 = c.f69117a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_corner_radius_small : C20059R.dimen.mcsdk_corner_radius_medium : C20059R.dimen.mcsdk_corner_radius_large);
    }

    /* renamed from: a */
    public void mo58461a(View view, String str, String str2, InAppMessage.Size size, InAppMessage.Size size2) {
        View viewFindViewById = view.findViewById(mo58444f());
        if (viewFindViewById == null) {
            return;
        }
        Context context = view.getContext();
        float fM58457b = m58457b(context, size2);
        float fM58449a = m58449a(context, size);
        C46023c1.m145029r0(viewFindViewById, C20233g.m58474a(C20233g.m58472a(context, str, C20059R.color.mcsdk_iam_default_message_background), fM58457b, C20233g.m58472a(context, str2, C20059R.color.mcsdk_iam_default_border), fM58449a));
        if (viewFindViewById instanceof ClippingConstraintLayout) {
            ((ClippingConstraintLayout) viewFindViewById).setClippingDetails(fM58449a, fM58457b);
        }
    }

    /* renamed from: a */
    public void mo58434a(View view, String str) {
        View viewFindViewById = view.findViewById(mo58445g());
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(C20233g.m58472a(view.getContext(), str, C20059R.color.mcsdk_iam_default_window_background));
    }

    /* renamed from: a */
    private float m58449a(Context context, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        Resources resources = context.getResources();
        int i14 = c.f69117a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_border_width_small : C20059R.dimen.mcsdk_border_width_medium : C20059R.dimen.mcsdk_border_width_large);
    }

    /* renamed from: a */
    public void m58460a(View view, C20237k c20237k) {
        if (c20237k == null || view == null) {
            return;
        }
        InAppMessage inAppMessageM58496d = c20237k.m58496d();
        mo58434a(view, inAppMessageM58496d.windowColor());
        mo58461a(view, inAppMessageM58496d.backgroundColor(), inAppMessageM58496d.borderColor(), inAppMessageM58496d.borderWidth(), inAppMessageM58496d.cornerRadius());
        m58458b(view, inAppMessageM58496d.title());
        m58453a(view, inAppMessageM58496d.body());
        m58452a(view, m58456a(inAppMessageM58496d) ? inAppMessageM58496d.closeButton() : C20152a.m58045a());
        List<InAppMessage.Button> listButtons = inAppMessageM58496d.buttons();
        if (listButtons == null || listButtons.isEmpty()) {
            View viewFindViewById = view.findViewById(mo58437b());
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else {
            ArrayList arrayList = new ArrayList(listButtons);
            Collections.sort(arrayList, new a());
            mo58433a(view, inAppMessageM58496d.buttonConfiguration(), arrayList);
        }
        m58451a(view, c20237k.m58497e(), inAppMessageM58496d.media(), inAppMessageM58496d.type());
        mo58438b(view, c20237k);
    }

    /* renamed from: a */
    private void m58452a(View view, InAppMessage.CloseButton closeButton) {
        ImageButton imageButton = (ImageButton) view.findViewById(mo58441c());
        if (imageButton == null) {
            return;
        }
        if (closeButton == null) {
            imageButton.setVisibility(8);
            return;
        }
        C46023c1.m144972I0(imageButton, 1.0f);
        imageButton.setVisibility(0);
        imageButton.setTag(closeButton);
        imageButton.setOnClickListener(this.f69110a);
        m58450a(imageButton);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* renamed from: a */
    public void mo58433a(View view, InAppMessage.ButtonConfig buttonConfig, List<InAppMessage.Button> list) {
        int i14;
        Context context = view.getContext();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(mo58437b());
        ?? r64 = 0;
        if (buttonConfig == InAppMessage.ButtonConfig.stacked) {
            linearLayout.setOrientation(1);
            i14 = C20059R.layout.mcsdk_iam_stacked_button;
        } else {
            linearLayout.setOrientation(0);
            i14 = C20059R.layout.mcsdk_iam_sbs_button;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int size = list.size();
        int i15 = 0;
        while (i15 < 2 && i15 < size) {
            InAppMessage.Button button = list.get(i15);
            Button button2 = (Button) layoutInflaterFrom.inflate(i14, linearLayout, (boolean) r64);
            Typeface typeface = this.f69111b;
            if (typeface != null) {
                button2.setTypeface(typeface, r64);
            }
            C20233g.m58475a(button2, button.text(), C20233g.m58472a(context, button.fontColor(), C20059R.color.mcsdk_iam_default_font_color), mo58436b(context.getResources(), button.fontSize()), C20233g.m58473a(InAppMessage.Alignment.center));
            C46023c1.m145029r0(button2, C20233g.m58474a(C20233g.m58472a(context, button.backgroundColor(), C20059R.color.mcsdk_iam_default_btn_background), m58457b(context, button.cornerRadius()), C20233g.m58472a(context, button.borderColor(), C20059R.color.mcsdk_iam_default_border), m58449a(context, button.borderWidth())));
            button2.setTag(button);
            button2.setOnClickListener(this.f69110a);
            linearLayout.addView(button2);
            if (i15 == 0 && size > 1) {
                if (buttonConfig == InAppMessage.ButtonConfig.stacked) {
                    m58459b(linearLayout);
                } else {
                    m58454a((ViewGroup) linearLayout);
                }
            }
            i15++;
            r64 = 0;
        }
    }

    /* renamed from: a */
    public static boolean m58456a(InAppMessage inAppMessage) {
        if ((inAppMessage.type() == InAppMessage.Type.full || inAppMessage.type() == InAppMessage.Type.modal) && inAppMessage.closeButton() == null) {
            return (inAppMessage.buttons() == null || inAppMessage.buttons().isEmpty()) ? false : true;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m58455a(InAppMessage.TextField textField) {
        return (textField == null || TextUtils.isEmpty(textField.text())) ? false : true;
    }
}
