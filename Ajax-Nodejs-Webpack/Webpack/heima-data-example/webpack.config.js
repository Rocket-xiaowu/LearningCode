const HtmlWebpackPlugin = require('html-webpack-plugin')
const MiniCssExtractPlugin = require('mini-css-extract-plugin')
const CssMinimizerWebpackPlugin = require('css-minimizer-webpack-plugin')
const path = require('path');
const webpack = require('webpack');
const out = {

  // 设置打包模式为开发模式,使用相关的内置优化
  // mode: "development",

  // 配置入口
  entry: {
    'login': path.join(__dirname, 'src/login/index.js'),
    'content': path.join(__dirname, 'src/content/index.js'),
    'publish': path.join(__dirname, 'src/publish/index.js')
  },

  // 配置出口
  output: {
    path: path.join(__dirname, 'dist'),
    filename: './[name]/index.js',
    clean: true//打包之前会清空指定文件
  },

  // 插件，提供更多功能，比如携带html
  plugins: [
    new HtmlWebpackPlugin({
      filename: path.join(__dirname, 'dist/login/index.html'),
      template: path.join(__dirname, 'public/login.html'),
      useCDN: process.env.NODE_ENV === 'production',
      chunks: ['login']
    }),
    new HtmlWebpackPlugin({
      filename: path.join(__dirname, 'dist/content/index.html'),
      template: path.join(__dirname, 'public/content.html'),
      useCDN: process.env.NODE_ENV === 'production',
      chunks: ['content']
    }),
    new HtmlWebpackPlugin({
      filename: path.join(__dirname, 'dist/publish/index.html'),
      template: path.join(__dirname, 'public/publish.html'),
      useCDN: process.env.NODE_ENV === 'production',
      chunks: ['publish']
    }),
    // 用于生成单独的css文件
    new MiniCssExtractPlugin({
      filename: './[name]/index.css'
    }),
    new webpack.DefinePlugin({
      'process.env.NODE_ENV': JSON.stringify(process.env.NODE_ENV)
    })
  ],

  // 加载器(可以识别更多文件)
  module: {
    rules: [
      {
        test: /\.css$/i,
        // use: ["style-loader", "css-loader"],
        use: [process.env.NODE_ENV === 'development' ? 'style-loader' : MiniCssExtractPlugin.loader, "css-loader"],
      },
      {
        test: /\.less$/i,
        use: [process.env.NODE_ENV === 'development' ? 'style-loader' : MiniCssExtractPlugin.loader,
          "css-loader",
          "less-loader",
        ]
      },
      {
        test: /\.(png|jpg|jpeg|gif)$/i,
        type: 'asset',
        generator: {
          filename: 'assets/[hash][ext][query]'
        },
      },
    ],
  },

  // 配置压缩css,优化打包的过程
  optimization: {
    // 最小化
    minimizer: [
      // 由于引入该插件压缩css，导致JS代码无法压缩，使用 `...` 来保留JS的压缩，或者下载其他插件压缩JS
      `...`,
      new CssMinimizerWebpackPlugin(),
    ],
  },
  devServer: {
    static: './dist/login',
    port: 8888,
  },
  // 解析别名
  resolve: {
    alias: {
      '@': path.join(__dirname, 'src')
    }
  }
};

// 报错提醒
if (process.env.NODE_ENV === 'development') {
  out.devtool = 'inline-source-map'
}

// 不打包第三方库
if (process.env.NODE_ENV === 'production') {
  out.externals = {
    'bootstrap/dist/css/bootstrap.min.css': 'bootstrap',
    'axios': 'axios',
    'form-serialize': 'serialize',
    '@wangeditor/editor': 'wangEditor',
  }
}
module.exports = out