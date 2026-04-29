package com.iamnazmul.crypto_app_websocket.presentation.util

import android.content.Context
import androidx.core.content.ContextCompat
import com.iamnazmul.crypto_app_websocket.R

object TradingViewHtmlProvider {
    fun getHtml(context: Context, symbol: String): String {
        val backgroundColor = String.format(
            "#%06X",
            0xFFFFFF and ContextCompat.getColor(context, R.color.black)
        )

        val html = """
            <html>
              <head>
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <style>
                  html, body {
                    margin: 0;
                    padding: 0;
                    background: $backgroundColor;
                    height: 100%;
                    width: 100%;
                    overflow: hidden;
                  }
                  #tradingview_chart {
                    height: 100%;
                    width: 100%;
                    border: none !important;
                    outline: none !important;
                  }
                </style>
              </head>
              <body>
                <div class="tradingview-widget-container">
                  <div id="tradingview_chart"></div>
                </div>
                <script type="text/javascript" src="https://s3.tradingview.com/tv.js"></script>
                <script type="text/javascript">
                  new TradingView.widget({
                    "container_id": "tradingview_chart",
                    "width": "100%",
                    "height": "100%",
                    "symbol": "$symbol",
                    "interval": "15",
                    "timezone": "Etc/UTC",
                    "theme": "dark",
                    "style": "1",
                    "locale": "en",
                    "backgroundColor": "$backgroundColor",
                    "gridColor": "$backgroundColor",
                    "toolbar_bg": "$backgroundColor",
                    "hide_side_toolbar": true,
                    "hide_legend": false,
                    "allow_symbol_change": false,
                    "details": false,
                    "hide_top_toolbar": false,
                    "save_image": false,
                  });
                </script>
              </body>
            </html>
        """

        return html
    }
}